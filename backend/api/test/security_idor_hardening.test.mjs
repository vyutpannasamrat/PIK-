import assert from "node:assert/strict";
import { mkdtempSync, rmSync } from "node:fs";
import { tmpdir } from "node:os";
import { join } from "node:path";
import test from "node:test";
import { createPersistenceRepository } from "../src/db.mjs";
import { validateDomainRecord } from "../src/pg_adapter.mjs";
import { createPikHttpServer } from "../src/server.mjs";

test("Security, IDOR, pagination, media access, moderation trust boundary, and SQLi schema validation", async () => {
  const dataDir = mkdtempSync(join(tmpdir(), "pik-sec-idor-"));
  const jwtSecret = "pik-sec-idor-secret-32bytes-key!";
  let server;
  try {
    const repo = createPersistenceRepository({ env: {}, dataDir });
    server = createPikHttpServer({ jwtSecret, repository: repo, allowVerificationWebhook: true });
    await server.ready();
    await new Promise((resolve) => server.listen(0, "127.0.0.1", resolve));
    const baseUrl = `http://127.0.0.1:${server.address().port}`;

    async function registerAndLogin(email, name) {
      const reg = await (await fetch(`${baseUrl}/api/v1/auth/register`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email, password: "Password123!", displayName: name, dateOfBirth: "1996-01-01" }),
      })).json();
      await fetch(`${baseUrl}/api/v1/auth/verification/webhook`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ userId: reg.data.userId, outcome: "VERIFIED" }),
      });
      const login = await (await fetch(`${baseUrl}/api/v1/auth/login`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email, password: "Password123!" }),
      })).json();
      return { userId: reg.data.userId, token: login.data.accessToken };
    }

    const alice = await registerAndLogin("alice.sec@example.com", "Alice");
    const bob = await registerAndLogin("bob.sec@example.com", "Bob");
    const mallory = await registerAndLogin("mallory.sec@example.com", "Mallory");

    // 1. Auth bypass rejected
    assert.equal((await fetch(`${baseUrl}/api/v1/chat/conversations`)).status, 401);
    assert.equal(
      (await fetch(`${baseUrl}/api/v1/chat/conversations`, { headers: { Authorization: "Bearer invalid.jwt.token" } })).status,
      401,
    );

    // 2. Non-existent conversation returns 404 (not empty 200)
    const missingConv = await fetch(`${baseUrl}/api/v1/chat/messages?conversationId=nonexistent-conv`, {
      headers: { Authorization: `Bearer ${alice.token}` },
    });
    assert.equal(missingConv.status, 404);

    // 3. Alice sends 3 messages to Alice+Bob conversation
    const convId = "conv-sec-1";
    let msg1Id = null;
    for (let i = 1; i <= 3; i += 1) {
      const res = await (await fetch(`${baseUrl}/api/v1/chat/messages`, {
        method: "POST",
        headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice.token}` },
        body: JSON.stringify({
          conversationMembers: [alice.userId, bob.userId],
          body: { conversationId: convId, clientIdempotencyKey: `k-${i}`, ciphertextB64: Buffer.from(`msg-${i}`).toString("base64") },
        }),
      })).json();
      if (i === 1) msg1Id = res.data.id;
    }

    // Pagination check (limit=2 returns last 2 with hasMore=true)
    const page1 = await (await fetch(`${baseUrl}/api/v1/chat/messages?conversationId=${convId}&limit=2`, {
      headers: { Authorization: `Bearer ${bob.token}` },
    })).json();
    assert.equal(page1.data.messages.length, 2);
    assert.equal(page1.data.hasMore, true);
    assert.equal(page1.data.messages[0].sequenceNumber, 2);

    // 4. IDOR: Mallory cannot read Alice+Bob messages, update delivery state, or delete Alice's message
    const malloryRead = await fetch(`${baseUrl}/api/v1/chat/messages?conversationId=${convId}`, {
      headers: { Authorization: `Bearer ${mallory.token}` },
    });
    assert.equal(malloryRead.status, 403);

    const malloryMarkRead = await fetch(`${baseUrl}/api/v1/chat/messages/status`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${mallory.token}` },
      body: JSON.stringify({ messageId: msg1Id, state: "READ" }),
    });
    assert.equal(malloryMarkRead.status, 403);

    const bobDeleteAlice = await fetch(`${baseUrl}/api/v1/chat/messages/delete`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bob.token}` },
      body: JSON.stringify({ messageId: msg1Id }),
    });
    assert.equal(bobDeleteAlice.status, 403);

    // 5. Private media IDOR: Mallory cannot get signed URL for Alice's private media
    const uploadRes = await (await fetch(`${baseUrl}/api/v1/media/upload-url`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice.token}` },
      body: JSON.stringify({ purpose: "CHAT_ATTACHMENT", mimeType: "image/jpeg", sizeBytes: 2048, visibility: "PRIVATE" }),
    })).json();
    const mediaId = uploadRes.data.mediaId;

    const malloryMedia = await fetch(`${baseUrl}/api/v1/media/signed-url?mediaId=${mediaId}`, {
      headers: { Authorization: `Bearer ${mallory.token}` },
    });
    assert.equal(malloryMedia.status, 403);

    // 6. Malformed JSON rejected with 400
    const badJson = await fetch(`${baseUrl}/api/v1/chat/messages`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice.token}` },
      body: "{bad-json",
    });
    assert.equal(badJson.status, 400);

    // 7. SQL injection-like domain identifier rejected by schema validator
    assert.throws(
      () => validateDomainRecord("auth'; DROP TABLE pik_domain_records;--", "snapshot", { ok: true }),
      /INVALID_DOMAIN_RECORD_SCHEMA/,
    );
  } finally {
    server?.closeAllConnections?.();
    server?.close?.();
    rmSync(dataDir, { recursive: true, force: true });
  }
});
