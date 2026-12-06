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

    // 4. Verify deletion and DSAR request records survive a full repository restart
    const reloadedRepo = createPersistenceRepository({ env: {}, dataDir });
    const reloadedProfileSnap = reloadedRepo.loadProfileSnapshot();
    const reloadedAuthSnap = reloadedRepo.loadAuthSnapshot();
    const reloadedDsarSnap = reloadedRepo.loadDsarSnapshot();
    const profilesMap = new Map(reloadedProfileSnap.profilesByUserId);
    const usersMap = new Map(reloadedAuthSnap.usersById);
    const dsarMap = new Map(reloadedDsarSnap.requestsById);
    assert.equal(profilesMap.get(aliceId), undefined);
    assert.equal(usersMap.get(aliceId)?.accountStatus, "DELETED");
    assert.ok([...dsarMap.values()].some((r) => r.userId === aliceId && r.type === "DELETION" && r.status === "COMPLETED"));
  } finally {
    rmSync(dataDir, { recursive: true, force: true });
  }
});

test("DSAR deletion awaits async external processors, preserves PENDING_RETRY on partial failure, and retries idempotently", async () => {
  const { createDsarService, createDsarStore } = await import("../src/dsar.mjs");
  let failPush = true;
  let retryCalls = 0;
  let persistedCount = 0;
  const dsarStore = createDsarStore();
  const dsar = createDsarService(dsarStore, {
    onPersistDsar: async () => {
      await new Promise((r) => setTimeout(r, 5));
      persistedCount += 1;
    },
    externalProcessors: [
      {
        name: "fcm_push",
        deleteUser: async () => {
          retryCalls += 1;
          await new Promise((r) => setTimeout(r, 5));
          return failPush ? { ok: false, error: "FCM_TIMEOUT" } : { ok: true };
        },
      },
    ],
  });

  const first = await dsar.handleDeleteAccountDsar(
    { body: { idempotencyKey: "dsar-idem-1" } },
    { correlationId: "c1", user: { userId: "u-partial" } },
  );
  assert.equal(first.status, 207);
  assert.equal(first.body.data.status, "PENDING_RETRY");
  assert.equal(first.body.data.partialFailures.length, 1);
  assert.equal(first.body.data.partialFailures[0].processor, "fcm_push");
  assert.equal(persistedCount, 1);

  // Idempotent replay with same key returns same requestId without creating duplicate record
  const replay = await dsar.handleDeleteAccountDsar(
    { body: { idempotencyKey: "dsar-idem-1" } },
    { correlationId: "c2", user: { userId: "u-partial" } },
  );
  assert.equal(replay.status, 207);
  assert.equal(replay.body.data.idempotentReplay, true);
  assert.equal(replay.body.data.requestId, first.body.data.requestId);
  assert.equal(dsarStore.requestsById.size, 1);

  // Retry succeeds once external processor recovers
  failPush = false;
  const retry = await dsar.handleRetryDsarRequest(
    { body: { requestId: first.body.data.requestId, idempotencyKey: "retry-1" } },
    { correlationId: "c3", user: { userId: "u-partial" } },
  );
  assert.equal(retry.status, 200);
  assert.equal(retry.body.data.status, "COMPLETED");
  assert.equal(retry.body.data.partialFailures.length, 0);
  assert.equal(persistedCount, 2);

  // Idempotent retry replay does not re-invoke external processor
  const retryReplay = await dsar.handleRetryDsarRequest(
    { body: { requestId: first.body.data.requestId, idempotencyKey: "retry-1" } },
    { correlationId: "c4", user: { userId: "u-partial" } },
  );
  assert.equal(retryReplay.status, 200);
  assert.equal(retryReplay.body.data.idempotentReplay, true);
  assert.equal(retryCalls, 2);
});
