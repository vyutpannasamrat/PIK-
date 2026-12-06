import assert from "node:assert/strict";
import http from "node:http";
import path from "node:path";
import test from "node:test";
import { createPersistenceRepository } from "../src/db.mjs";
import { createPostgresAdapter } from "../src/pg_adapter.mjs";
import { createPikHttpServer } from "../src/server.mjs";

test("production mode fails closed when no PostgreSQL/Supabase credentials are provided", () => {
  assert.throws(
    () => createPersistenceRepository({ env: { PIK_ENV: "production" } }),
    /PRODUCTION_DB_NOT_CONFIGURED/,
  );
});

test("PostgreSQL SQL adapter executes BEGIN/COMMIT/ROLLBACK transactions, optimistic concurrency, and migrations", async () => {
  const executedSql = [];
  const rows = new Map();
  let version = 1;

  const mockPgClient = {
    async query(sql, params = []) {
      executedSql.push(sql.trim().split(/\s+/)[0]);
      if (sql.includes("SELECT 1")) return { rows: [{ "?column?": 1 }] };
      if (sql.startsWith("INSERT INTO pik_domain_records")) {
        rows.set(`${params[0]}:${params[1]}`, { payload: params[2], version });
        return { rows: [{ version }] };
      }
      if (sql.startsWith("UPDATE pik_domain_records")) {
        const current = rows.get(`${params[0]}:${params[1]}`);
        if (!current || current.version !== params[3]) return { rows: [] };
        version += 1;
        rows.set(`${params[0]}:${params[1]}`, { payload: params[2], version });
        return { rows: [{ version }] };
      }
      return { rows: [] };
    },
  };

  const repo = createPersistenceRepository({ env: { PIK_ENV: "production" }, sqlClient: mockPgClient });
  assert.equal(repo.mode, "postgresql_sql");

  const health = await repo.checkHealthStatus();
  assert.equal(health.connected, true);
  assert.equal(health.databaseBackend, "postgresql_sql");

  // Transaction commit
  await repo.withTransaction(async () => {
    await repo.pgAdapter.upsertDomainRecord("finance", "k1", { total: "100.00" });
  });
  assert.ok(executedSql.includes("BEGIN") && executedSql.includes("COMMIT"));

  // Transaction rollback on error
  await assert.rejects(
    () =>
      repo.withTransaction(async () => {
        throw new Error("tx_abort");
      }),
    /tx_abort/,
  );
  assert.ok(executedSql.includes("ROLLBACK"));

  // Optimistic concurrency conflict
  await assert.rejects(
    () => repo.pgAdapter.upsertDomainRecord("finance", "k1", { total: "200.00" }, 999),
    /VERSION_CONFLICT/,
  );

  // Migration execution & rollback SQL parsing
  const migrationsDir = path.resolve(process.cwd(), "backend/supabase/migrations");
  const applied = await repo.pgAdapter.applyMigrations(migrationsDir);
  assert.ok(applied.includes("0010_runtime_domain_tables.sql"));
  const rolledBack = await repo.pgAdapter.rollbackMigration(
    path.join(migrationsDir, "0010_runtime_domain_tables_rollback.sql"),
  );
  assert.equal(rolledBack, "0010_runtime_domain_tables_rollback.sql");
});

test("Supabase PostgREST adapter persists over HTTP and health check reports 503 when DB unreachable", async () => {
  const receivedPosts = [];
  const fakeSupabase = http.createServer((req, res) => {
    const chunks = [];
    req.on("data", (c) => chunks.push(c));
    req.on("end", () => {
      if (req.method === "POST") {
        receivedPosts.push(JSON.parse(Buffer.concat(chunks).toString("utf8")));
        res.writeHead(201, { "Content-Type": "application/json" });
        return res.end("[]");
      }
      res.writeHead(200, { "Content-Type": "application/json" });
      return res.end("[]");
    });
  });
  await new Promise((resolve) => fakeSupabase.listen(0, "127.0.0.1", resolve));
  const supabaseUrl = `http://127.0.0.1:${fakeSupabase.address().port}`;

  try {
    const repo = createPersistenceRepository({
      env: { PIK_ENV: "production", SUPABASE_URL: supabaseUrl, SUPABASE_SERVICE_ROLE_KEY: "service-role-test" },
    });
    const server = createPikHttpServer({ jwtSecret: "secret-32-bytes-minimum-test-key", repository: repo });
    await new Promise((resolve) => server.listen(0, "127.0.0.1", resolve));
    const apiBase = `http://127.0.0.1:${server.address().port}`;

    const h1 = await fetch(`${apiBase}/api/v1/health`);
    assert.equal(h1.status, 200);
    assert.equal((await h1.json()).data.connected, true);

    await repo.saveSupportSnapshot({
      tickets: new Map([["t1", { id: "t1" }]]),
      messagesByTicket: new Map(),
      internalNotesByTicket: new Map(),
      historyByTicket: new Map(),
      auditEvents: [],
      ticketSeq: 1001,
    });
    assert.equal(receivedPosts.length, 1);
    assert.equal(receivedPosts[0].domain, "support");

    // Shut down fakeSupabase -> /api/v1/health MUST report 503 connected: false
    fakeSupabase.closeAllConnections?.();
    await new Promise((resolve) => fakeSupabase.close(resolve));

    const h2 = await fetch(`${apiBase}/api/v1/health`);
    assert.equal(h2.status, 503);
    assert.equal((await h2.json()).data.connected, false);

    server.closeAllConnections?.();
    await new Promise((resolve) => server.close(resolve));
  } finally {
    try {
      fakeSupabase.close();
    } catch {}
  }
});
