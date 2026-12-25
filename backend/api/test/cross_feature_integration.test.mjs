import assert from "node:assert/strict";
import { mkdtempSync, rmSync } from "node:fs";
import { tmpdir } from "node:os";
import { join } from "node:path";
import test from "node:test";
import { createPersistenceRepository } from "../src/db.mjs";
import { createPikHttpServer } from "../src/server.mjs";

test("Cross-feature integration: block propagation, report->moderation, consent override, notif OFF, and DSAR cascade", async () => {
  const dataDir = mkdtempSync(join(tmpdir(), "pik-xfeat-"));
  const jwtSecret = "pik-xfeat-secret-32bytes-key!!!!";
  let server1;
  let server2;
  try {
    const repo1 = createPersistenceRepository({ env: {}, dataDir });
    server1 = createPikHttpServer({ jwtSecret, repository: repo1, allowVerificationWebhook: true });
    await server1.ready();
    server1.adminOps.provisionStaff({
      email: "mod@pik.in",
      displayName: "Human Mod",
      role: "TRUST_SAFETY_ADMIN",
      password: "ModPassword123!",
    });
    await new Promise((resolve) => server1.listen(0, "127.0.0.1", resolve));
    const baseUrl = `http://127.0.0.1:${server1.address().port}`;

    async function jsonReq(url, path, { method = "GET", token = null, body = null, headers = {} } = {}) {
      const res = await fetch(`${url}${path}`, {
        method,
        headers: {
          "Content-Type": "application/json",
          ...(token ? { Authorization: `Bearer ${token}` } : {}),
          ...headers,
        },
        ...(body !== null ? { body: JSON.stringify(body) } : {}),
      });
      return { status: res.status, headers: res.headers, json: await res.json().catch(() => null) };
    }

    async function regAndVerify(email, name) {
      const reg = await jsonReq(baseUrl, "/api/v1/auth/register", {
        method: "POST",
        body: { email, password: "Password123!", displayName: name, dateOfBirth: "1995-05-05" },
      });
      assert.equal(reg.status, 201);
      await jsonReq(baseUrl, "/api/v1/auth/verification/webhook", {
        method: "POST",
        body: { userId: reg.json.data.userId, outcome: "VERIFIED" },
      });
      const login = await jsonReq(baseUrl, "/api/v1/auth/login", {
        method: "POST",
        body: { email, password: "Password123!" },
      });
      return { userId: reg.json.data.userId, token: login.json.data.accessToken };
    }

    const alice = await regAndVerify("alice.xf@example.com", "Alice");
    const bob = await regAndVerify("bob.xf@example.com", "Bob");
    const carol = await regAndVerify("carol.xf@example.com", "Carol");

    // 1. Setup profiles & active match (Alice <-> Carol) + social post + pending rank proposal
    await jsonReq(baseUrl, "/api/v1/profiles/me", {
      method: "PUT",
      token: alice.token,
      body: { displayName: "Alice", bio: "Designer", city: "Bengaluru", interests: ["music"], visibility: "PUBLIC" },
    });
    await jsonReq(baseUrl, "/api/v1/profiles/me", {
      method: "PUT",
      token: bob.token,
      body: { displayName: "Bob", bio: "Runner", city: "Bengaluru", interests: ["running"], visibility: "PUBLIC" },
    });
    const post = await jsonReq(baseUrl, "/api/v1/social/posts", {
      method: "POST",
      token: alice.token,
      body: { body: "Alice hello circle", mode: "FRIENDS", audience: "PUBLIC" },
    });
    assert.equal(post.status, 201);

    // Match Alice <-> Carol and start a mutual rank proposal
    const reqMatch = await jsonReq(baseUrl, "/api/v1/matches/requests", {
      method: "POST",
      token: alice.token,
      body: { targetUserId: carol.userId, mode: "FRIENDS" },
    });
    assert.equal(reqMatch.status, 201);
    const acceptMatch = await jsonReq(baseUrl, "/api/v1/matches/requests/respond", {
      method: "POST",
      token: carol.token,
      body: { requestId: reqMatch.json.data.request.id, decision: "ACCEPT" },
    });
    assert.equal(acceptMatch.status, 200);
    const connId = acceptMatch.json.data.connection.id;
    const rankProp = await jsonReq(baseUrl, "/api/v1/connections/rank", {
      method: "POST",
      token: alice.token,
      body: {
        connection: { id: connId, userA: alice.userId, userB: carol.userId, currentRank: "FRIEND", status: "ACTIVE" },
        targetRank: "CLOSE_FRIEND",
      },
    });
    assert.equal(rankProp.status, 202);

    // 2. Alice withdraws DISCOVERY_DATING consent -> client CANNOT spoof consents.DISCOVERY_DATING=true
    await jsonReq(baseUrl, "/api/v1/consents", {
      method: "POST",
      token: alice.token,
      body: { consentType: "DISCOVERY_DATING", granted: false, policyVersion: "2026-12-01" },
    });
    const spoofedDating = await jsonReq(baseUrl, "/api/v1/discovery?mode=DATING", {
      method: "POST",
      token: alice.token,
      body: { consents: { DISCOVERY_DATING: true }, candidates: [] },
    });
    assert.equal(spoofedDating.status, 403);
    assert.equal(spoofedDating.json.error.code, "CONSENT_REQUIRED");

    // 3. Alice blocks Bob via /api/v1/profiles/block -> propagates to Discover, Connect, Chat, Social, Search, Notifications!
    const blockRes = await jsonReq(baseUrl, "/api/v1/profiles/block", {
      method: "POST",
      token: alice.token,
      body: { targetUserId: bob.userId },
    });
    assert.equal(blockRes.status, 200);

    // Discover excludes Bob even when client omits blockedUserIds
    const disc = await jsonReq(baseUrl, "/api/v1/discovery?mode=FRIENDS", {
      method: "POST",
      token: alice.token,
      body: {
        candidates: [
          { userId: bob.userId, displayName: "Bob", city: "Bengaluru", ageEligible18Plus: true, friendsEnabled: true },
          { userId: carol.userId, displayName: "Carol", city: "Bengaluru", ageEligible18Plus: true, friendsEnabled: true },
        ],
      },
    });
    assert.deepEqual(disc.json.data.candidates.map((c) => c.userId), [carol.userId]);

    // Connect rejects Bob's request to Alice
    const matchBlocked = await jsonReq(baseUrl, "/api/v1/matches/requests", {
      method: "POST",
      token: bob.token,
      body: { targetUserId: alice.userId, mode: "FRIENDS" },
    });
    assert.equal(matchBlocked.status, 403);

    // Chat rejects message from Bob to Alice
    const chatBlocked = await jsonReq(baseUrl, "/api/v1/chat/messages", {
      method: "POST",
      token: bob.token,
      body: {
        conversationMembers: [alice.userId, bob.userId],
        body: { conversationId: "conv-ab", clientIdempotencyKey: "k-ab", ciphertextB64: "ZW5j" },
      },
    });
    assert.equal(chatBlocked.status, 403);

    // Social hides Alice's post from Bob
    const feedForBob = await jsonReq(baseUrl, "/api/v1/social/feed?mode=FRIENDS", { token: bob.token });
    assert.equal(feedForBob.json.data.posts.some((p) => p.id === post.json.data.id), false);

    // Search hides Bob from Alice
    const searchBob = await jsonReq(baseUrl, "/api/v1/search?q=bob&category=PEOPLE", { token: alice.token });
    assert.equal(searchBob.json.data.people.length, 0);

    // Notification dispatch suppressed between blocked users
    const notifBlocked = await jsonReq(baseUrl, "/api/v1/notifications/dispatch", {
      method: "POST",
      token: bob.token,
      body: { notificationId: "n-blk-1", recipientUserId: alice.userId },
    });
    assert.equal(notifBlocked.json.data.dispatched, false);
    assert.equal(notifBlocked.json.data.suppressedReason, "USER_BLOCKED");

    // 4. Carol sets notificationMode=OFF -> dispatch suppressed
    await jsonReq(baseUrl, "/api/v1/settings", {
      method: "PUT",
      token: carol.token,
      body: { notificationMode: "OFF" },
    });
    const notifOff = await jsonReq(baseUrl, "/api/v1/notifications/dispatch", {
      method: "POST",
      token: carol.token,
      body: { notificationId: "n-off-1", recipientUserId: carol.userId },
    });
    assert.equal(notifOff.json.data.dispatched, false);
    assert.equal(notifOff.json.data.suppressedReason, "NOTIFICATIONS_OFF");

    // 5. Profile report reaches human moderation cases queue
    const rep = await jsonReq(baseUrl, "/api/v1/profiles/report", {
      method: "POST",
      token: alice.token,
      body: { targetUserId: bob.userId, reason: "HARASSMENT", details: "Unwanted messages" },
    });
    assert.equal(rep.status, 201);
    const modLogin = await jsonReq(baseUrl, "/api/v1/admin/auth/login", {
      method: "POST",
      body: { email: "mod@pik.in", password: "ModPassword123!" },
    });
    const queue = await jsonReq(baseUrl, "/api/v1/admin/moderation/cases", { token: modLogin.json.data.accessToken });
    assert.ok(queue.json.data.cases.some((c) => c.targetUserId === bob.userId && c.category === "HARASSMENT"));

    // 6. Failure & recovery checks: unconfigured storage -> 503, idempotency replay header
    const up = await jsonReq(baseUrl, "/api/v1/media/upload-url", {
      method: "POST",
      token: alice.token,
      body: { purpose: "PROFILE_PHOTO", mimeType: "image/jpeg", sizeBytes: 10 },
    });
    const putFail = await jsonReq(baseUrl, "/api/v1/media/blob", {
      method: "POST",
      token: alice.token,
      body: { mediaId: up.json.data.mediaId, contentBase64: Buffer.from([0xff, 0xd8, 0xff, 0xe0]).toString("base64") },
    });
    assert.equal(putFail.status, 503);

    const idem1 = await jsonReq(baseUrl, "/api/v1/promises", {
      method: "POST",
      token: carol.token,
      headers: { "Idempotency-Key": "xf-idem-promise" },
      body: { title: "Idempotent Promise" },
    });
    const idem2 = await jsonReq(baseUrl, "/api/v1/promises", {
      method: "POST",
      token: carol.token,
      headers: { "Idempotency-Key": "xf-idem-promise" },
      body: { title: "Idempotent Promise" },
    });
    assert.equal(idem1.status, 201);
    assert.equal(idem2.headers.get("x-idempotency-replayed"), "true");

    // 7. DSAR account deletion cascades to sessions, matches, rank proposals, social posts, and persists across restart!
    const del = await jsonReq(baseUrl, "/api/v1/privacy/dsar/delete", {
      method: "DELETE",
      token: alice.token,
    });
    assert.equal(del.status, 200);
    assert.ok(del.json.data.stepsCompleted.includes("MATCHING_AND_CONNECTIONS_ARCHIVED"));
    assert.ok(del.json.data.stepsCompleted.includes("RANK_PROPOSALS_CLEARED"));

    // Alice's token is now revoked
    const afterDelAuth = await jsonReq(baseUrl, "/api/v1/profiles/me", { token: alice.token });
    assert.equal(afterDelAuth.status, 401);

    // Carol no longer sees Alice as an active match
    const carolMatches = await jsonReq(baseUrl, "/api/v1/matches", { token: carol.token });
    assert.equal(carolMatches.json.data.matches.length, 0);

    // Restart server against same dataDir and verify post-deletion state persisted
    server1.closeAllConnections?.();
    server1.close();
    const repo2 = createPersistenceRepository({ env: {}, dataDir });
    server2 = createPikHttpServer({ jwtSecret, repository: repo2 });
    await server2.ready();
    await new Promise((resolve) => server2.listen(0, "127.0.0.1", resolve));
    const baseUrl2 = `http://127.0.0.1:${server2.address().port}`;
    const postRestartMatches = await jsonReq(baseUrl2, "/api/v1/matches", { token: carol.token });
    assert.equal(postRestartMatches.json.data.matches.length, 0);
  } finally {
    server1?.closeAllConnections?.();
    server1?.close?.();
    server2?.closeAllConnections?.();
    server2?.close?.();
    rmSync(dataDir, { recursive: true, force: true });
  }
});
