import assert from "node:assert/strict";
import { createHmac } from "node:crypto";
import { mkdtempSync, rmSync } from "node:fs";
import { tmpdir } from "node:os";
import { join } from "node:path";
import test from "node:test";
import { createPersistenceRepository } from "../src/db.mjs";
import { createPikHttpServer } from "../src/server.mjs";

function signJwt(sub, secret, extra = {}) {
  const header = Buffer.from(JSON.stringify({ alg: "HS256", typ: "JWT" })).toString("base64url");
  const payload = Buffer.from(
    JSON.stringify({ sub, exp: Math.floor(Date.now() / 1000) + 3600, ageEligible18Plus: true, ...extra }),
  ).toString("base64url");
  const sig = createHmac("sha256", secret).update(`${header}.${payload}`).digest("base64url");
  return `${header}.${payload}.${sig}`;
}

async function withServer(fn) {
  const dataDir = mkdtempSync(join(tmpdir(), "pik-chat-safety-"));
  const jwtSecret = "pik-chat-safety-secret-32bytes";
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

test("persistent chat, delivery/read states, deletion, blocking, reporting, and auditable human moderation", async () => {
  await withServer(async (baseUrl, jwtSecret) => {
    const aliceToken = signJwt("alice-1", jwtSecret);
    const bobToken = signJwt("bob-2", jwtSecret);
    const unverifiedModToken = signJwt("mod-unverified", jwtSecret, { role: "MODERATOR" });
    const staffModToken = signJwt("mod-human-1", jwtSecret, { role: "MODERATOR", staff_verified: true });

    // 1. Alice sends ciphertext message to conv-1
    const sendRes = await fetch(`${baseUrl}/api/v1/chat/messages`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${aliceToken}` },
      body: JSON.stringify({
        conversationId: "conv-1",
        conversationMembers: ["alice-1", "bob-2"],
        clientIdempotencyKey: "idem-1",
        ciphertextB64: "ZW5jcnlwdGVkLWhlbGxv",
      }),
    });
    assert.equal(sendRes.status, 201);
    const msg = (await sendRes.json()).data;
    assert.equal(msg.sequenceNumber, 1);
    assert.equal(msg.deliveryState, "SENT");

    // 2. Bob reads conversation list & history and marks READ
    const convs = await fetch(`${baseUrl}/api/v1/chat/conversations`, {
      headers: { Authorization: `Bearer ${bobToken}` },
    });
    assert.equal(convs.status, 200);
    assert.equal((await convs.json()).data.conversations.length, 1);

    const readRes = await fetch(`${baseUrl}/api/v1/chat/messages/status`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bobToken}` },
      body: JSON.stringify({ messageId: msg.id, state: "READ" }),
    });
    assert.equal(readRes.status, 200);
    assert.equal((await readRes.json()).data.deliveryState, "READ");

    // 3. Alice deletes message (tombstone)
    const delRes = await fetch(`${baseUrl}/api/v1/chat/messages/delete`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${aliceToken}` },
      body: JSON.stringify({ messageId: msg.id }),
    });
    assert.equal(delRes.status, 200);
    assert.equal((await delRes.json()).data.deletedForAll, true);

    // 4. Bob blocks Alice -> Alice cannot send to conv-1
    const blockRes = await fetch(`${baseUrl}/api/v1/safety/block`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bobToken}` },
      body: JSON.stringify({ targetUserId: "alice-1" }),
    });
    assert.equal(blockRes.status, 200);

    const blockedSend = await fetch(`${baseUrl}/api/v1/chat/messages`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${aliceToken}` },
      body: JSON.stringify({
        conversationId: "conv-1",
        clientIdempotencyKey: "idem-2",
        ciphertextB64: "ZW5jcnlwdGVkLWJsb2NrZWQ=",
      }),
    });
    assert.equal(blockedSend.status, 403);
    assert.equal((await blockedSend.json()).error.code, "USER_BLOCKED");

    // 5. Bob reports Alice -> creates persistent moderation case
    const reportRes = await fetch(`${baseUrl}/api/v1/safety/reports`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bobToken}` },
      body: JSON.stringify({ targetUserId: "alice-1", category: "HARASSMENT", description: "Unwanted messages" }),
    });
    assert.equal(reportRes.status, 201);
    const modCase = (await reportRes.json()).data;
    assert.equal(modCase.status, "OPEN");

    // 6. Client-supplied isHumanReviewer: true cannot bypass server-side staff_verified check
    const spoofAttempt = await fetch(`${baseUrl}/api/v1/safety/moderation/decide`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${unverifiedModToken}` },
      body: JSON.stringify({ caseId: modCase.id, decision: "SUSPENDED", isHumanReviewer: true }),
    });
    assert.equal(spoofAttempt.status, 202);
    assert.equal((await spoofAttempt.json()).data.status, "IN_REVIEW");

    // 7. Trusted human staff assigns, decides, and writes audit log; Alice appeals
    const assignRes = await fetch(`${baseUrl}/api/v1/safety/moderation/assign`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${staffModToken}` },
      body: JSON.stringify({ caseId: modCase.id }),
    });
    assert.equal(assignRes.status, 200);

    const decideRes = await fetch(`${baseUrl}/api/v1/safety/moderation/decide`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${staffModToken}` },
      body: JSON.stringify({ caseId: modCase.id, decision: "SUSPENDED", rationale: "Verified violation" }),
    });
    assert.equal(decideRes.status, 200);
    assert.equal((await decideRes.json()).data.decidedByStaffId, "mod-human-1");

    const appealRes = await fetch(`${baseUrl}/api/v1/safety/moderation/appeal`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${aliceToken}` },
      body: JSON.stringify({ caseId: modCase.id, reason: "Requesting second review" }),
    });
    assert.equal(appealRes.status, 201);

    const auditRes = await fetch(`${baseUrl}/api/v1/safety/moderation/audit-logs`, {
      headers: { Authorization: `Bearer ${staffModToken}` },
    });
    assert.equal(auditRes.status, 200);
    const logs = (await auditRes.json()).data.auditLogs;
    assert.ok(logs.some((l) => l.action === "MODERATION_DECISION" && l.actorId === "mod-human-1"));
  });
});

test("E2EE prekey bundle upload and atomic one-time prekey consumption", async () => {
  await withServer(async (baseUrl, jwtSecret) => {
    const aliceToken = signJwt("alice-prekey", jwtSecret);
    const bobToken = signJwt("bob-prekey", jwtSecret);

    const uploadRes = await fetch(`${baseUrl}/api/v1/keys/prekeys`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bobToken}` },
      body: JSON.stringify({
        identityKeyPublicB64: "ik-bob",
        signedPreKeyPublicB64: "spk-bob",
        signedPreKeySignatureB64: "sig-bob",
        oneTimePreKeys: ["opk-1", "opk-2"],
      }),
    });
    assert.equal(uploadRes.status, 201);
    assert.equal((await uploadRes.json()).data.availableOneTimePreKeys, 2);

    const fetch1 = await fetch(`${baseUrl}/api/v1/keys/prekeys?userId=bob-prekey`, {
      headers: { Authorization: `Bearer ${aliceToken}` },
    });
    assert.equal(fetch1.status, 200);
    const body1 = (await fetch1.json()).data;
    assert.equal(body1.identityKeyPublicB64, "ik-bob");
    assert.equal(body1.oneTimePreKey, "opk-1");

    const fetch2 = await fetch(`${baseUrl}/api/v1/keys/prekeys?userId=bob-prekey`, {
      headers: { Authorization: `Bearer ${aliceToken}` },
    });
    assert.equal(fetch2.status, 200);
    assert.equal((await fetch2.json()).data.oneTimePreKey, "opk-2");

    const fetch3 = await fetch(`${baseUrl}/api/v1/keys/prekeys?userId=bob-prekey`, {
      headers: { Authorization: `Bearer ${aliceToken}` },
    });
    assert.equal(fetch3.status, 200);
    assert.equal((await fetch3.json()).data.oneTimePreKey, null);
  });
});
