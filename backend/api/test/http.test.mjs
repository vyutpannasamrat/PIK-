import test from "node:test";
import assert from "node:assert/strict";
import { createHmac } from "node:crypto";
import { mkdtempSync, rmSync } from "node:fs";
import { tmpdir } from "node:os";
import { join } from "node:path";
import { PassThrough } from "node:stream";
import { createPersistenceRepository } from "../src/db.mjs";
import { createPikHttpServer } from "../src/server.mjs";
import { TransactionalOutboxWorker } from "../src/outboxWorker.mjs";
import { RedisRestRateLimiter } from "../src/rateLimiter.mjs";

function signJwt(payload, secret) {
  const headerB64 = Buffer.from(JSON.stringify({ alg: "HS256", typ: "JWT" })).toString("base64url");
  const payloadB64 = Buffer.from(JSON.stringify(payload)).toString("base64url");
  const sigB64 = createHmac("sha256", secret).update(`${headerB64}.${payloadB64}`).digest("base64url");
  return `${headerB64}.${payloadB64}.${sigB64}`;
}

function invokeHttp(server, { method = "GET", url = "/", headers = {}, body = null }) {
  return new Promise((resolve) => {
    const req = new PassThrough();
    req.method = method;
    req.url = url;
    req.headers = Object.fromEntries(Object.entries(headers).map(([k, v]) => [k.toLowerCase(), v]));

    const res = new PassThrough();
    const resHeaders = {};
    let statusCode = 200;
    const chunks = [];
    res.writeHead = (code, hdrs = {}) => {
      statusCode = code;
      Object.assign(resHeaders, hdrs);
    };
    res.on("data", (c) => chunks.push(c));
    res.on("end", () => {
      const raw = Buffer.concat(chunks).toString("utf8");
      resolve({ status: statusCode, headers: resHeaders, json: raw ? JSON.parse(raw) : null });
    });

    server.emit("request", req, res);
    if (body !== null) {
      req.end(typeof body === "string" ? body : JSON.stringify(body));
    } else {
      req.end();
    }
  });
}

test("REM-011 HTTP server serves /api/v1/health and enforces JWT + chat/discovery routes", async () => {
  const jwtSecret = "http-test-secret";
  const dataDir = mkdtempSync(join(tmpdir(), "pik-http-test-"));
  try {
    const repository = createPersistenceRepository({ env: {}, dataDir });
    const server = createPikHttpServer({ jwtSecret, repository });

  const health = await invokeHttp(server, { method: "GET", url: "/api/v1/health" });
  assert.equal(health.status, 200);
  assert.equal(health.json.data.status, "ok");

  const unauth = await invokeHttp(server, {
    method: "POST",
    url: "/api/v1/chat/messages",
    headers: { "Content-Type": "application/json" },
    body: {},
  });
  assert.equal(unauth.status, 401);

  const token = signJwt(
    { sub: "u1", role: "authenticated", exp: Math.floor(Date.now() / 1000) + 3600, app_metadata: { age_18_plus: true } },
    jwtSecret,
  );

  const sent = await invokeHttp(server, {
    method: "POST",
    url: "/api/v1/chat/messages",
    headers: {
      "Content-Type": "application/json",
      Authorization: `Bearer ${token}`,
    },
    body: {
      conversationMembers: ["u1", "u2"],
      body: { conversationId: "c-http-1", clientIdempotencyKey: `k-http-${Date.now()}`, ciphertextB64: "ZW5j" },
    },
  });
  assert.equal(sent.status, 201);
  assert.equal(sent.json.data.sequenceNumber, 1);

  const discoveryDenied = await invokeHttp(server, {
    method: "POST",
    url: "/api/v1/discovery?mode=DATING",
    headers: {
      "Content-Type": "application/json",
      Authorization: `Bearer ${token}`,
    },
    body: { consents: { DISCOVERY_DATING: false }, candidates: [] },
  });
  assert.equal(discoveryDenied.status, 403);
  } finally {
    rmSync(dataDir, { recursive: true, force: true });
  }
});

test("REM-048 TransactionalOutboxWorker delivers idempotently and tracks failures", async () => {
  const publishedIds = [];
  const markedPublished = [];
  const markedFailed = [];
  const pending = [
    { id: "e1", event_type: "MESSAGE_SENT" },
    { id: "e2", event_type: "FAIL_ONCE" },
    { id: "e1", event_type: "MESSAGE_SENT" },
  ];

  const worker = new TransactionalOutboxWorker({
    fetchPendingEvents: async () => pending,
    publishEvent: async (evt) => {
      if (evt.event_type === "FAIL_ONCE") throw new Error("transient");
      publishedIds.push(evt.id);
    },
    markPublished: async (id) => markedPublished.push(id),
    markFailed: async (id, reason) => markedFailed.push({ id, reason }),
  });

  const summary = await worker.runOnce();
  assert.deepEqual(summary, { scanned: 3, published: 1, failed: 1 });
  assert.deepEqual(publishedIds, ["e1"]);
  assert.deepEqual(markedPublished, ["e1", "e1"]);
  assert.equal(markedFailed.length, 1);
});

test("REM-012 RedisRestRateLimiter enforces window cap via REST pipeline", async () => {
  let counter = 0;
  const limiter = new RedisRestRateLimiter({
    restUrl: "https://redis.example.test",
    restToken: "test-token",
    maxRequests: 2,
    fetchImpl: async () => {
      counter += 1;
      return {
        ok: true,
        json: async () => [{ result: counter }],
      };
    },
  });

  assert.equal(await limiter.allow("u1"), true);
  assert.equal(await limiter.allow("u1"), true);
  assert.equal(await limiter.allow("u1"), false);
});

test("withZeroTrustGuard deduplicates POST mutations by Idempotency-Key header", async () => {
  const { withZeroTrustGuard, okResponse } = await import("../src/middleware.mjs");
  let executions = 0;
  const guarded = withZeroTrustGuard(
    (req, { correlationId }) => {
      executions += 1;
      return okResponse(201, { created: executions }, correlationId);
    },
  );

  const first = guarded({
    method: "POST",
    path: "/api/v1/finance/expenses",
    headers: { "idempotency-key": "idem-header-1" },
    authUser: { userId: "u-idem" },
  });
  const second = guarded({
    method: "POST",
    path: "/api/v1/finance/expenses",
    headers: { "idempotency-key": "idem-header-1" },
    authUser: { userId: "u-idem" },
  });

  assert.equal(first.status, 201);
  assert.equal(second.status, 201);
  assert.equal(executions, 1);
  assert.equal(second.body.data.created, 1);
  assert.equal(second.headers["X-Idempotency-Replayed"], "true");
});

test("withZeroTrustGuard awaits async RedisRestRateLimiter and enforces 429 on limit", async () => {
  const { withZeroTrustGuard, okResponse } = await import("../src/middleware.mjs");
  let count = 0;
  const asyncLimiter = {
    async allow() {
      count += 1;
      return count <= 1;
    },
  };
  const guarded = withZeroTrustGuard(
    (_req, { correlationId }) => okResponse(200, { ok: true }, correlationId),
    { rateLimiter: asyncLimiter },
  );
  const first = await guarded({ method: "GET", path: "/x", authUser: { userId: "u-async" } });
  const second = await guarded({ method: "GET", path: "/x", authUser: { userId: "u-async" } });
  assert.equal(first.status, 200);
  assert.equal(second.status, 429);
});

test("MOD-0008 POST /api/v1/celebrations/overlap ignores personalBelief and POST /api/v1/promises persists", async () => {
  const jwtSecret = "mod8-test-secret";
  const dataDir = mkdtempSync(join(tmpdir(), "pik-mod8-test-"));
  try {
    const repository = createPersistenceRepository({ env: {}, dataDir });
    const server = createPikHttpServer({ jwtSecret, repository });
    await server.ready();
    const token = signJwt(
      { sub: "u-mod8", role: "authenticated", exp: Math.floor(Date.now() / 1000) + 3600, app_metadata: { age_18_plus: true } },
      jwtSecret,
    );
    const overlap = await invokeHttp(server, {
      method: "POST",
      url: "/api/v1/celebrations/overlap",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${token}` },
      body: { prefsA: ["music", "lights"], prefsB: ["lights", "food"], personalBelief: "ignored" },
    });
    assert.equal(overlap.status, 200);
    assert.equal(overlap.json.data.modelId, "MOD-0008");
    assert.equal(overlap.json.data.personalBeliefUsed, false);
    assert.equal(overlap.json.data.overlapScore, 0.3333);

    const created = await invokeHttp(server, {
      method: "POST",
      url: "/api/v1/promises",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${token}` },
      body: { title: "Sunday Call", recurrenceRule: "WEEKLY" },
    });
    assert.equal(created.status, 201);
    const listed = await invokeHttp(server, {
      method: "GET",
      url: "/api/v1/promises",
      headers: { Authorization: `Bearer ${token}` },
    });
    assert.equal(listed.status, 200);
    assert.equal(listed.json.data.promises.some((p) => p.title === "Sunday Call"), true);
  } finally {
    rmSync(dataDir, { recursive: true, force: true });
  }
});

test("POST /api/v1/admin/outbox/drain enforces RBAC, drains idempotently, and server.shutdown flushes cleanly", async () => {
  const jwtSecret = "outbox-admin-secret-32bytes!!!!!";
  const dataDir = mkdtempSync(join(tmpdir(), "pik-outbox-http-"));
  try {
    const repository = createPersistenceRepository({ env: {}, dataDir });
    const server = createPikHttpServer({ jwtSecret, repository });
    await server.ready();
    server.adminOps.provisionStaff({
      email: "ops@pik.in",
      displayName: "Ops Admin",
      role: "OPS_ADMIN",
      password: "OpsPassword123!",
    });
    server.enqueueOutboxEvent({ eventType: "TEST_DOMAIN_EVENT", payload: { ok: true } });

    const userToken = signJwt(
      { sub: "u-regular", role: "authenticated", exp: Math.floor(Date.now() / 1000) + 3600 },
      jwtSecret,
    );
    const denied = await invokeHttp(server, {
      method: "POST",
      url: "/api/v1/admin/outbox/drain",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${userToken}` },
      body: {},
    });
    assert.equal(denied.status, 403);

    const staffLogin = await invokeHttp(server, {
      method: "POST",
      url: "/api/v1/admin/auth/login",
      headers: { "Content-Type": "application/json" },
      body: { email: "ops@pik.in", password: "OpsPassword123!" },
    });
    assert.equal(staffLogin.status, 200);
    const staffToken = staffLogin.json.data.accessToken;

    const drained = await invokeHttp(server, {
      method: "POST",
      url: "/api/v1/admin/outbox/drain",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${staffToken}` },
      body: { batchSize: 10 },
    });
    assert.equal(drained.status, 200);
    assert.equal(drained.json.data.published, 1);
    assert.equal(drained.json.data.remainingPending, 0);

    const drainedAgain = await invokeHttp(server, {
      method: "POST",
      url: "/api/v1/admin/outbox/drain",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${staffToken}` },
      body: { batchSize: 10 },
    });
    assert.equal(drainedAgain.status, 200);
    assert.equal(drainedAgain.json.data.published, 0);

    await server.shutdown(2000);
  } finally {
    rmSync(dataDir, { recursive: true, force: true });
  }
});
