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

    // 8. Security headers & CORS Idempotency-Key header present
    const healthRes = await fetch(`${baseUrl}/api/v1/health`);
    assert.equal(healthRes.headers.get("x-content-type-options"), "nosniff");
    assert.equal(healthRes.headers.get("x-frame-options"), "DENY");
    assert.equal(healthRes.headers.get("referrer-policy"), "no-referrer");
    assert.equal(healthRes.headers.get("cache-control"), "no-store");
    assert.match(healthRes.headers.get("access-control-allow-headers") ?? "", /Idempotency-Key/i);
  } finally {
    server?.closeAllConnections?.();
    server?.close?.();
    rmSync(dataDir, { recursive: true, force: true });
  }
});

test("Every SQL migration CREATE TABLE has ENABLE ROW LEVEL SECURITY across 0001–0012", async () => {
  const { readdirSync, readFileSync } = await import("node:fs");
  const { join, resolve } = await import("node:path");
  const migDir = resolve(import.meta.dirname, "../../supabase/migrations");
  const files = readdirSync(migDir).filter((f) => f.endsWith(".sql") && !f.includes("rollback")).sort();
  const created = new Set();
  const rlsEnabled = new Set();
  for (const f of files) {
    const sql = readFileSync(join(migDir, f), "utf8");
    for (const m of sql.matchAll(/CREATE TABLE IF NOT EXISTS\s+([a-z_][a-z0-9_]*)/gi)) {
      created.add(m[1].toLowerCase());
    }
    for (const m of sql.matchAll(/ALTER TABLE\s+([a-z_][a-z0-9_]*)\s+ENABLE ROW LEVEL SECURITY/gi)) {
      rlsEnabled.add(m[1].toLowerCase());
    }
  }
  const missingRls = [...created].filter((t) => !rlsEnabled.has(t)).sort();
  assert.deepEqual(missingRls, [], `Tables missing ENABLE ROW LEVEL SECURITY: ${missingRls.join(", ")}`);
  assert.ok(created.size >= 40, `Expected 40+ tables, found ${created.size}`);
});

test("createConnectionRankService ignores client-spoofed bothConfirmed=true until both distinct participants confirm", async () => {
  const { createConnectionRankService } = await import("../src/connection.mjs");
  const svc = createConnectionRankService();
  const connection = { id: "conn-zt-1", userA: "alice", userB: "bob", currentRank: "FRIEND", status: "ACTIVE" };

  const spoofAttempt = svc.handleRankTransition(
    { body: { connection, targetRank: "PARTNER", bothConfirmed: true, confirmExclusive: true } },
    { correlationId: "c1", user: { userId: "alice" } },
  );
  assert.equal(spoofAttempt.status, 202);
  assert.equal(spoofAttempt.body.data.status, "PENDING_MUTUAL_CONFIRMATION");

  const outsider = svc.handleRankTransition(
    { body: { connection, targetRank: "PARTNER", confirmExclusive: true } },
    { correlationId: "c2", user: { userId: "mallory" } },
  );
  assert.equal(outsider.status, 403);

  const bobConfirm = svc.handleRankTransition(
    { body: { connection, targetRank: "PARTNER", confirmExclusive: true } },
    { correlationId: "c3", user: { userId: "bob" } },
  );
  assert.equal(bobConfirm.status, 200);
  assert.equal(bobConfirm.body.data.currentRank, "PARTNER");
  assert.equal(bobConfirm.body.data.externalDiscoveryPaused, true);
});

test("Connection rank proposals, finance IDOR protection, media signed URL format, and cleanup authorization", async () => {
  const { createConnectionRankService, createConnectionStore } = await import("../src/connection.mjs");
  const { createFinanceService, createFinanceStore } = await import("../src/finance.mjs");
  const { createMediaService, createMediaStore } = await import("../src/media.mjs");
  const { createSocialService, createSocialStore } = await import("../src/social.mjs");
  const dataDir = mkdtempSync(join(tmpdir(), "pik-persist-conn-"));
  try {
    // 1. Connection rank proposal survives repository restart
    const repo1 = createPersistenceRepository({ env: {}, dataDir });
    const connSvc1 = createConnectionRankService(createConnectionStore(repo1.loadConnectionSnapshot() ?? undefined), {
      onPersist: (s) => repo1.saveConnectionSnapshot(s),
    });
    const connection = { id: "conn-r1", userA: "alice", userB: "bob", currentRank: "FRIEND", status: "ACTIVE" };
    assert.equal(
      connSvc1.handleRankTransition({ body: { connection, targetRank: "CRUSH" } }, { correlationId: "r1", user: { userId: "alice" } }).status,
      202,
    );
    const repo2 = createPersistenceRepository({ env: {}, dataDir });
    const connSvc2 = createConnectionRankService(createConnectionStore(repo2.loadConnectionSnapshot() ?? undefined), {
      onPersist: (s) => repo2.saveConnectionSnapshot(s),
    });
    const promoted = connSvc2.handleRankTransition({ body: { connection, targetRank: "CRUSH" } }, { correlationId: "r2", user: { userId: "bob" } });
    assert.equal(promoted.status, 200);
    assert.equal(promoted.body.data.currentRank, "CRUSH");

    // 2. Finance IDOR protection: outsider cannot list or settle another couple's ledger
    const finSvc = createFinanceService(createFinanceStore());
    finSvc.handleCreateExpense(
      {
        body: {
          connectionId: "conn-fin-1",
          title: "Dinner",
          totalAmount: "500.00",
          idempotencyKey: "k-fin-1",
          shares: [
            { participantId: "alice", shareAmount: "250.00" },
            { participantId: "bob", shareAmount: "250.00" },
          ],
        },
      },
      { correlationId: "f1", user: { userId: "alice" } },
    );
    assert.equal(
      finSvc.handleListExpenses({ query: { connectionId: "conn-fin-1" } }, { correlationId: "f2", user: { userId: "mallory" } }).status,
      403,
    );
    assert.equal(
      finSvc.handleConfirmSettlement({ body: { connectionId: "conn-fin-1" } }, { correlationId: "f3", user: { userId: "mallory" } }).status,
      403,
    );
    assert.equal(
      finSvc.handleListExpenses({ query: { connectionId: "conn-fin-1" } }, { correlationId: "f4", user: { userId: "bob" } }).status,
      200,
    );

    // 3. Media signedUrl matches GET /api/v1/media/blob?mediaId=... and cleanup is owner-scoped
    const mediaStore = createMediaStore();
    const mediaSvc = createMediaService(mediaStore, { signingSecret: "test-sec" });
    const reqUp = await mediaSvc.handleRequestUploadUrl(
      { body: { purpose: "PROFILE_PHOTO", mimeType: "image/jpeg", sizeBytes: 100 }, nowMs: 1000 },
      { correlationId: "m1", user: { userId: "alice" } },
    );
    const sig = mediaSvc.handleGetSignedUrl(
      { query: { mediaId: reqUp.body.data.mediaId }, nowMs: 1000 },
      { correlationId: "m2", user: { userId: "alice" } },
    );
    assert.match(sig.body.data.signedUrl, /^\/api\/v1\/media\/blob\?mediaId=/);
    const malloryClean = mediaSvc.handleCleanupOrphans(
      { nowMs: 10_000_000 },
      { correlationId: "m3", user: { userId: "mallory" } },
    );
    assert.equal(malloryClean.body.data.cleanedOrphans, 0);
    const aliceClean = mediaSvc.handleCleanupOrphans(
      { nowMs: 10_000_000 },
      { correlationId: "m4", user: { userId: "alice" } },
    );
    assert.equal(aliceClean.body.data.cleanedOrphans, 1);

    // 4. Social feed pagination bounds
    const socialSvc = createSocialService(createSocialStore());
    for (let i = 0; i < 3; i += 1) {
      socialSvc.handleCreatePost(
        { body: { body: `Post ${i}`, mode: "FRIENDS", audience: "PUBLIC" } },
        { correlationId: `s${i}`, user: { userId: "alice", ageEligible18Plus: true } },
      );
    }
    const page = socialSvc.handleGetFeed(
      { query: { mode: "FRIENDS", limit: "2" } },
      { correlationId: "sp1", user: { userId: "bob" } },
    );
    assert.equal(page.body.data.posts.length, 2);
    assert.equal(page.body.data.hasMore, true);
  } finally {
    rmSync(dataDir, { recursive: true, force: true });
  }
});
