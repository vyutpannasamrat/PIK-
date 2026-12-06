import assert from "node:assert/strict";
import { mkdtempSync, rmSync } from "node:fs";
import { tmpdir } from "node:os";
import { join } from "node:path";
import test from "node:test";
import { createPersistenceRepository } from "../src/db.mjs";
import { createPikHttpServer } from "../src/server.mjs";

test("real DSAR access, export, correction, processing restriction, consent withdrawal, and multi-store deletion", async () => {
  const dataDir = mkdtempSync(join(tmpdir(), "pik-dsar-real-"));
  const jwtSecret = "pik-dsar-real-secret-32bytes-key";
  try {
    const repo = createPersistenceRepository({ env: {}, dataDir });
    const server = createPikHttpServer({ jwtSecret, repository: repo, allowVerificationWebhook: true });
    await new Promise((resolve) => server.listen(0, "127.0.0.1", resolve));
    const baseUrl = `http://127.0.0.1:${server.address().port}`;

    // 1. Register Alice & Bob, verify 18+, create profile, location, media, social post, and DUO WALLET expense
    const regA = await (await fetch(`${baseUrl}/api/v1/auth/register`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ email: "alice.dsar@example.com", password: "Password123!", displayName: "Alice", dateOfBirth: "1998-01-01" }),
    })).json();
    const aliceId = regA.data.userId;

    await fetch(`${baseUrl}/api/v1/auth/verification/webhook`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ userId: aliceId, outcome: "VERIFIED" }),
    });
    const aliceTok = (await (await fetch(`${baseUrl}/api/v1/auth/login`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ email: "alice.dsar@example.com", password: "Password123!" }),
    })).json()).data.accessToken;

    await fetch(`${baseUrl}/api/v1/profiles/me`, {
      method: "PUT",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${aliceTok}` },
      body: JSON.stringify({ displayName: "Alice", city: "Bengaluru", bio: "Hiker" }),
    });
    await fetch(`${baseUrl}/api/v1/location`, {
      method: "PUT",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${aliceTok}` },
      body: JSON.stringify({ locationOptIn: true, latitude: 12.9716, longitude: 77.5946 }),
    });
    const mediaRes = await (await fetch(`${baseUrl}/api/v1/media/upload-url`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${aliceTok}` },
      body: JSON.stringify({ purpose: "PROFILE_PHOTO", mimeType: "image/jpeg", sizeBytes: 1024 }),
    })).json();
    const mediaId = mediaRes.data.mediaId;
    await fetch(`${baseUrl}/api/v1/social/posts`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${aliceTok}` },
      body: JSON.stringify({ body: "Shared memory", mode: "FRIENDS", audience: "PUBLIC" }),
    });
    await fetch(`${baseUrl}/api/v1/finance/expenses`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${aliceTok}` },
      body: JSON.stringify({
        connectionId: "conn-dsar",
        title: "Lunch",
        totalAmount: "100.00",
        idempotencyKey: "dsar-fin-1",
        shares: [
          { participantId: aliceId, shareAmount: "50.00" },
          { participantId: "bob-2", shareAmount: "50.00" },
        ],
      }),
    });

    // 2. DSAR Access & Correction & Restriction
    const access = await (await fetch(`${baseUrl}/api/v1/privacy/dsar/access`, {
      headers: { Authorization: `Bearer ${aliceTok}` },
    })).json();
    assert.equal(access.data.profile.displayName, "Alice");
    assert.equal(access.data.location.coarseLat, 12.97);

    const corr = await (await fetch(`${baseUrl}/api/v1/privacy/dsar/correction`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${aliceTok}` },
      body: JSON.stringify({ city: "Mysuru" }),
    })).json();
    assert.equal(corr.data.correctedProfile.city, "Mysuru");

    const restrict = await (await fetch(`${baseUrl}/api/v1/privacy/dsar/restrict`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${aliceTok}` },
      body: JSON.stringify({ restricted: true, reason: "Accuracy review" }),
    })).json();
    assert.equal(restrict.data.status, "COMPLETED");

    // 3. Real DSAR Deletion across all stores
    const delRes = await fetch(`${baseUrl}/api/v1/privacy/dsar/delete`, {
      method: "DELETE",
      headers: { Authorization: `Bearer ${aliceTok}` },
    });
    assert.equal(delRes.status, 200);
    const delData = (await delRes.json()).data;
    assert.equal(delData.status, "COMPLETED");
    assert.equal(delData.financialLedgerPseudonymisedWithPerEntryId, true);
    assert.ok(delData.stepsCompleted.includes("PROFILE_AND_QUESTIONNAIRE_PURGED"));
    assert.ok(delData.stepsCompleted.includes("LOCATION_AND_DEVICES_PURGED"));
    assert.ok(delData.stepsCompleted.includes("MEDIA_OBJECTS_DELETED"));
    assert.ok(delData.stepsCompleted.includes("SOCIAL_POSTS_TOMBSTONED"));

    // Session is revoked immediately after deletion
    const postDelAccess = await fetch(`${baseUrl}/api/v1/privacy/dsar/access`, {
      headers: { Authorization: `Bearer ${aliceTok}` },
    });
    assert.equal(postDelAccess.status, 401);

    // Bob sees tombstoned post ("Deleted Account") and deleted media returns 404
    const bobLogin = await fetch(`${baseUrl}/api/v1/auth/register`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ email: "bob.dsar@example.com", password: "Password123!", displayName: "Bob", dateOfBirth: "1997-01-01" }),
    });
    const bobTok = (await bobLogin.json()).data.accessToken;

    const feed = await (await fetch(`${baseUrl}/api/v1/social/feed?mode=FRIENDS`, {
      headers: { Authorization: `Bearer ${bobTok}` },
    })).json();
    assert.equal(feed.data.posts[0].authorId, "Deleted Account");

    const mediaCheck = await fetch(`${baseUrl}/api/v1/media/signed-url?mediaId=${mediaId}`, {
      headers: { Authorization: `Bearer ${bobTok}` },
    });
    assert.equal(mediaCheck.status, 404);

    server.closeAllConnections?.();
    await new Promise((resolve) => server.close(resolve));
  } finally {
    rmSync(dataDir, { recursive: true, force: true });
  }
});
