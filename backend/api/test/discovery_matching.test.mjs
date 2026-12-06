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
  const dataDir = mkdtempSync(join(tmpdir(), "pik-disc-match-"));
  const jwtSecret = "pik-discovery-matching-secret-32";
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

test("discovery ranking, exclusion rules, duplicate prevention, cancel, accept, and mutual match", async () => {
  await withServer(async (baseUrl, jwtSecret) => {
    const aliceToken = signJwt("alice-1", jwtSecret, true);
    const bobToken = signJwt("bob-2", jwtSecret, true);
    const minorToken = signJwt("minor-3", jwtSecret, false);

    const candidates = [
      {
        userId: "bob-2",
        displayName: "Bob",
        city: "Bengaluru",
        profession: "Designer",
        sharedInterests: ["Coffee", "Hiking"],
        ageEligible18Plus: true,
        friendsEnabled: true,
        datingEnabled: true,
        casualEnabled: false,
        distanceKm: 3.2,
      },
      {
        userId: "blocked-9",
        displayName: "Blocked User",
        city: "Bengaluru",
        profession: "Engineer",
        sharedInterests: ["Hiking"],
        ageEligible18Plus: true,
        friendsEnabled: true,
        datingEnabled: true,
        casualEnabled: true,
        distanceKm: 1.0,
      },
      {
        userId: "underage-8",
        displayName: "Underage User",
        city: "Bengaluru",
        profession: "Student",
        sharedInterests: ["Gaming"],
        ageEligible18Plus: false,
        friendsEnabled: true,
        datingEnabled: false,
        casualEnabled: false,
        distanceKm: 2.0,
      },
    ];

    // Underage viewer blocked
    const minorDisc = await fetch(`${baseUrl}/api/v1/discovery?mode=FRIENDS`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${minorToken}` },
      body: JSON.stringify({ candidates }),
    });
    assert.equal(minorDisc.status, 403);

    // Dating without consent blocked
    const noConsentDating = await fetch(`${baseUrl}/api/v1/discovery?mode=DATING`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${aliceToken}` },
      body: JSON.stringify({ candidates, consents: { DISCOVERY_DATING: false } }),
    });
    assert.equal(noConsentDating.status, 403);

    // Valid discovery with locationOptIn & blockedUserIds
    const discRes = await fetch(`${baseUrl}/api/v1/discovery?mode=DATING`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${aliceToken}` },
      body: JSON.stringify({
        candidates,
        blockedUserIds: ["blocked-9"],
        consents: { DISCOVERY_DATING: true },
        locationOptIn: true,
        maxDistanceKm: 10,
        viewerCity: "Bengaluru",
      }),
    });
    assert.equal(discRes.status, 200);
    const discData = (await discRes.json()).data;
    assert.equal(discData.candidates.length, 1);
    assert.equal(discData.candidates[0].userId, "bob-2");
    assert.ok(discData.candidates[0].explanation.includes("DATING mode match"));

    // Send connection request Alice -> Bob
    const req1 = await fetch(`${baseUrl}/api/v1/matches/requests`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${aliceToken}` },
      body: JSON.stringify({ targetUserId: "bob-2", mode: "DATING", note: "Hey Bob!" }),
    });
    assert.equal(req1.status, 201);
    const req1Data = (await req1.json()).data;
    assert.equal(req1Data.outcome, "PENDING_ONE_SIDED");

    // Duplicate request prevented
    const dupReq = await fetch(`${baseUrl}/api/v1/matches/requests`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${aliceToken}` },
      body: JSON.stringify({ targetUserId: "bob-2", mode: "DATING" }),
    });
    assert.equal(dupReq.status, 409);

    // Cancel pending request in FRIENDS mode
    const friendsReq = await fetch(`${baseUrl}/api/v1/matches/requests`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${aliceToken}` },
      body: JSON.stringify({ targetUserId: "bob-2", mode: "FRIENDS" }),
    });
    const friendsReqId = (await friendsReq.json()).data.request.id;
    const cancelRes = await fetch(`${baseUrl}/api/v1/matches/requests/cancel`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${aliceToken}` },
      body: JSON.stringify({ requestId: friendsReqId }),
    });
    assert.equal(cancelRes.status, 200);
    assert.equal((await cancelRes.json()).data.request.status, "CANCELLED");

    // Bob accepts Alice's DATING request -> MUTUAL_MATCH_CREATED
    const acceptRes = await fetch(`${baseUrl}/api/v1/matches/requests/respond`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bobToken}` },
      body: JSON.stringify({ requestId: req1Data.request.id, decision: "ACCEPT" }),
    });
    assert.equal(acceptRes.status, 200);
    assert.equal((await acceptRes.json()).data.outcome, "MUTUAL_MATCH_CREATED");

    const aliceMatches = await fetch(`${baseUrl}/api/v1/matches`, {
      headers: { Authorization: `Bearer ${aliceToken}` },
    });
    assert.equal(aliceMatches.status, 200);
    assert.equal((await aliceMatches.json()).data.matches.length, 1);
  });
});
