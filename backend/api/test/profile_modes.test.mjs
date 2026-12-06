import assert from "node:assert/strict";
import { createHmac } from "node:crypto";
import { mkdtempSync, rmSync } from "node:fs";
import { tmpdir } from "node:os";
import { join } from "node:path";
import test from "node:test";
import { createPersistenceRepository } from "../src/db.mjs";
import { createPikHttpServer } from "../src/server.mjs";

function signJwt(sub, secret, ageEligible18Plus = true) {
  const header = Buffer.from(JSON.stringify({ alg: "HS256", typ: "JWT" })).toString("base64url");
  const payload = Buffer.from(
    JSON.stringify({ sub, exp: Math.floor(Date.now() / 1000) + 3600, ageEligible18Plus }),
  ).toString("base64url");
  const sig = createHmac("sha256", secret).update(`${header}.${payload}`).digest("base64url");
  return `${header}.${payload}.${sig}`;
}

async function withServer(fn) {
  const dataDir = mkdtempSync(join(tmpdir(), "pik-profile-test-"));
  const jwtSecret = "pik-profile-test-secret-32bytes";
  const repo = createPersistenceRepository({ env: {}, dataDir });
  const server = createPikHttpServer({ jwtSecret, repository: repo });
  await new Promise((resolve) => server.listen(0, "127.0.0.1", resolve));
  const baseUrl = `http://127.0.0.1:${server.address().port}`;
  try {
    await fn(baseUrl, jwtSecret);
  } finally {
    server.closeAllConnections?.();
    await new Promise((resolve) => server.close(resolve));
    rmSync(dataDir, { recursive: true, force: true });
  }
}

test("profile ownership, photo lifecycle, 3-mode isolation, block, consent withdrawal, and questionnaire", async () => {
  await withServer(async (baseUrl, jwtSecret) => {
    const aliceToken = signJwt("alice-1", jwtSecret, true);
    const bobToken = signJwt("bob-2", jwtSecret, true);
    const unverifiedToken = signJwt("unver-3", jwtSecret, false);

    // 1. Ownership enforcement on profile edit
    const forbidEdit = await fetch(`${baseUrl}/api/v1/profiles/me`, {
      method: "PUT",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bobToken}` },
      body: JSON.stringify({ targetUserId: "alice-1", displayName: "Hacked" }),
    });
    assert.equal(forbidEdit.status, 403);

    // 2. Alice creates profile with privateFields
    const putAlice = await fetch(`${baseUrl}/api/v1/profiles/me`, {
      method: "PUT",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${aliceToken}` },
      body: JSON.stringify({
        displayName: "Alice",
        bio: "Building calm tech & hiking",
        city: "Bengaluru",
        interests: ["hiking", "coffee"],
        lifestyle: { smoking: "no" },
        privateFields: { phone: "+919999999999", exactAddress: "Secret Lane 42" },
      }),
    });
    assert.equal(putAlice.status, 200);
    const aliceProfile = (await putAlice.json()).data;
    assert.equal(aliceProfile.completionPercent, 85); // missing photo
    assert.equal(aliceProfile.modes.FRIENDS.enabled, true);
    assert.equal(aliceProfile.modes.DATING.enabled, false);
    assert.equal(aliceProfile.modes.CASUAL.enabled, false);

    // 3. Photo validation, upload, reorder, delete
    const badMime = await fetch(`${baseUrl}/api/v1/profiles/me/photos`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${aliceToken}` },
      body: JSON.stringify({ mimeType: "image/svg+xml", sizeBytes: 1024, objectKey: "x.svg" }),
    });
    assert.equal(badMime.status, 400);

    const p1 = (await (await fetch(`${baseUrl}/api/v1/profiles/me/photos`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${aliceToken}` },
      body: JSON.stringify({ mimeType: "image/jpeg", sizeBytes: 2048, objectKey: "p1.jpg" }),
    })).json()).data.photo;
    const p2 = (await (await fetch(`${baseUrl}/api/v1/profiles/me/photos`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${aliceToken}` },
      body: JSON.stringify({ mimeType: "image/webp", sizeBytes: 4096, objectKey: "p2.webp" }),
    })).json()).data.photo;

    const reorder = await fetch(`${baseUrl}/api/v1/profiles/me/photos/reorder`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${aliceToken}` },
      body: JSON.stringify({ photoIds: [p2.id, p1.id] }),
    });
    assert.equal(reorder.status, 200);
    assert.equal((await reorder.json()).data.photos[0].id, p2.id);

    const delPhoto = await fetch(`${baseUrl}/api/v1/profiles/me/photos/delete`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${aliceToken}` },
      body: JSON.stringify({ photoId: p1.id }),
    });
    assert.equal(delPhoto.status, 200);
    assert.equal((await delPhoto.json()).data.photos.length, 1);

    // 4. Mode isolation: Bob can view Alice in FRIENDS (without privateFields), NOT in DATING
    const viewFriends = await fetch(`${baseUrl}/api/v1/profiles/view?userId=alice-1&mode=FRIENDS`, {
      headers: { Authorization: `Bearer ${bobToken}` },
    });
    assert.equal(viewFriends.status, 200);
    const viewed = (await viewFriends.json()).data;
    assert.equal(viewed.privateFields, undefined);
    assert.equal(viewed.activeMode, "FRIENDS");

    const viewDatingLeak = await fetch(`${baseUrl}/api/v1/profiles/view?userId=alice-1&mode=DATING`, {
      headers: { Authorization: `Bearer ${bobToken}` },
    });
    assert.equal(viewDatingLeak.status, 403);
    assert.equal((await viewDatingLeak.json()).error.code, "MODE_NOT_ACTIVE");

    // 5. Unverified 18+ cannot enable DATING
    const unverifiedDating = await fetch(`${baseUrl}/api/v1/profiles/me/modes`, {
      method: "PUT",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${unverifiedToken}` },
      body: JSON.stringify({ mode: "DATING", enabled: true, consentGranted: true }),
    });
    assert.equal(unverifiedDating.status, 403);
    assert.equal((await unverifiedDating.json()).error.code, "AGE_VERIFICATION_REQUIRED");

    // 6. Consent withdrawal immediately deactivates FRIENDS mode
    const withdrawFriends = await fetch(`${baseUrl}/api/v1/profiles/me/modes`, {
      method: "PUT",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${aliceToken}` },
      body: JSON.stringify({ mode: "FRIENDS", enabled: true, consentGranted: false }),
    });
    assert.equal(withdrawFriends.status, 200);
    assert.equal((await withdrawFriends.json()).data.mode.enabled, false);

    const viewAfterWithdraw = await fetch(`${baseUrl}/api/v1/profiles/view?userId=alice-1&mode=FRIENDS`, {
      headers: { Authorization: `Bearer ${bobToken}` },
    });
    assert.equal(viewAfterWithdraw.status, 403);

    // 7. Block enforcement + profile report
    const blockRes = await fetch(`${baseUrl}/api/v1/profiles/block`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${aliceToken}` },
      body: JSON.stringify({ targetUserId: "bob-2" }),
    });
    assert.equal(blockRes.status, 200);

    const viewBlocked = await fetch(`${baseUrl}/api/v1/profiles/view?userId=alice-1&mode=FRIENDS`, {
      headers: { Authorization: `Bearer ${bobToken}` },
    });
    assert.equal(viewBlocked.status, 403);
    assert.equal((await viewBlocked.json()).error.code, "PROFILE_BLOCKED");

    const reportRes = await fetch(`${baseUrl}/api/v1/profiles/report`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bobToken}` },
      body: JSON.stringify({ targetUserId: "alice-1", mode: "FRIENDS", reason: "HARASSMENT" }),
    });
    assert.equal(reportRes.status, 201);
    assert.equal((await reportRes.json()).data.status, "SUBMITTED_FOR_HUMAN_REVIEW");

    // 8. Adaptive non-repeating questionnaire
    const q1 = (await (await fetch(`${baseUrl}/api/v1/questionnaire/next`, {
      headers: { Authorization: `Bearer ${aliceToken}` },
    })).json()).data.question;
    assert.ok(q1?.id);

    const submitQ1 = await fetch(`${baseUrl}/api/v1/questionnaire/responses`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${aliceToken}` },
      body: JSON.stringify({ questionId: q1.id, selectedValues: [q1.options[0]] }),
    });
    assert.equal(submitQ1.status, 200);

    const q2 = (await (await fetch(`${baseUrl}/api/v1/questionnaire/next`, {
      headers: { Authorization: `Bearer ${aliceToken}` },
    })).json()).data.question;
    assert.notEqual(q2?.id, q1.id);
  });
});
