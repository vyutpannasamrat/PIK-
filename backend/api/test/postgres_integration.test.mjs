import assert from "node:assert/strict";
import http from "node:http";
import path from "node:path";
import test from "node:test";
import { createPersistenceRepository } from "../src/db.mjs";
import { createPikHttpServer } from "../src/server.mjs";

function createInMemorySqlStore() {
  const records = new Map();
  const executedSql = [];
  let failNextWrite = false;

  const client = {
    executedSql,
    records,
    setFailNextWrite(flag) {
      failNextWrite = flag;
    },
    async query(sql, params = []) {
      const verb = sql.trim().split(/\s+/)[0];
      executedSql.push(verb);
      if (sql.includes("SELECT 1")) return { rows: [{ "?column?": 1 }] };
      if (sql.includes("LIMIT 0")) return { rows: [] };
      if (sql.startsWith("SELECT domain, record_key, schema_version, payload, version FROM pik_domain_records")) {
        return {
          rows: [...records.values()].map((r) => ({
            domain: r.domain,
            record_key: r.record_key,
            schema_version: r.schema_version,
            payload: JSON.parse(r.payloadJson),
            version: r.version,
          })),
        };
      }
      if (sql.startsWith("SELECT record_key, schema_version, payload, version FROM pik_domain_records")) {
        const domain = params[0];
        return {
          rows: [...records.values()]
            .filter((r) => r.domain === domain)
            .map((r) => ({
              record_key: r.record_key,
              schema_version: r.schema_version,
              payload: JSON.parse(r.payloadJson),
              version: r.version,
            })),
        };
      }
      if (sql.startsWith("INSERT INTO pik_domain_records")) {
        if (failNextWrite) {
          failNextWrite = false;
          throw new Error("DB_WRITE_IO_ERROR");
        }
        const key = `${params[0]}:${params[1]}`;
        if (records.has(key)) return { rows: [] };
        const row = {
          domain: params[0],
          record_key: params[1],
          schema_version: params[2],
          payloadJson: params[3],
          version: 1,
        };
        records.set(key, row);
        return { rows: [{ version: 1, schema_version: row.schema_version }] };
      }
      if (sql.startsWith("UPDATE pik_domain_records")) {
        if (failNextWrite) {
          failNextWrite = false;
          throw new Error("DB_WRITE_IO_ERROR");
        }
        const key = `${params[0]}:${params[1]}`;
        const current = records.get(key);
        if (!current || current.version !== Number(params[4])) return { rows: [] };
        current.payloadJson = params[2];
        current.schema_version = params[3];
        current.version += 1;
        return { rows: [{ version: current.version, schema_version: current.schema_version }] };
      }
      return { rows: [] };
    },
  };
  return client;
}

test("production mode fails closed when no PostgreSQL/Supabase credentials are provided", () => {
  assert.throws(
    () => createPersistenceRepository({ env: { PIK_ENV: "production" } }),
    /PRODUCTION_DB_NOT_CONFIGURED/,
  );
});

test("PostgreSQL SQL adapter executes BEGIN/COMMIT/ROLLBACK, schema validation, optimistic concurrency, and migrations", async () => {
  const sqlClient = createInMemorySqlStore();
  const repo = createPersistenceRepository({ env: { PIK_ENV: "production" }, sqlClient });
  assert.equal(repo.mode, "postgresql_sql");

  const health = await repo.checkHealthStatus();
  assert.equal(health.connected, true);
  assert.equal(health.databaseBackend, "postgresql_sql");
  assert.equal(health.supportsTransactions, true);

  // Schema validation rejects invalid domain or array payload
  await assert.rejects(
    () => repo.pgAdapter.upsertDomainRecord("INVALID-DOMAIN!", "k1", { ok: true }),
    /INVALID_DOMAIN_RECORD_SCHEMA/,
  );
  await assert.rejects(
    () => repo.pgAdapter.upsertDomainRecord("finance", "k1", ["not-an-object"]),
    /INVALID_DOMAIN_RECORD_SCHEMA/,
  );

  // Transaction commit
  await repo.withTransaction(async () => {
    await repo.pgAdapter.upsertDomainRecord("finance", "k1", { total: "100.00" });
  });
  assert.ok(sqlClient.executedSql.includes("BEGIN") && sqlClient.executedSql.includes("COMMIT"));

  // Transaction rollback on error
  await assert.rejects(
    () =>
      repo.withTransaction(async () => {
        throw new Error("tx_abort");
      }),
    /tx_abort/,
  );
  assert.ok(sqlClient.executedSql.includes("ROLLBACK"));

  // Concurrent mutation safety: stale version rejected with VERSION_CONFLICT
  await assert.rejects(
    () => repo.pgAdapter.upsertDomainRecord("finance", "k1", { total: "200.00" }, 999),
    /VERSION_CONFLICT/,
  );

  // Migration execution & rollback SQL parsing
  const migrationsDir = path.resolve(import.meta.dirname, "../../supabase/migrations");
  const applied = await repo.pgAdapter.applyMigrations(migrationsDir);
  assert.ok(applied.includes("0010_runtime_domain_tables.sql"));
  const rolledBack = await repo.pgAdapter.rollbackMigration(
    path.join(migrationsDir, "0010_runtime_domain_tables_rollback.sql"),
  );
  assert.equal(rolledBack, "0010_runtime_domain_tables_rollback.sql");
});

test("PostgreSQL startup hydration survives server restarts and propagates write failures / version conflicts to HTTP", async () => {
  const sqlClient = createInMemorySqlStore();
  const jwtSecret = "pik-pg-hydration-secret-32bytes-key";
  let server1;
  let server2;
  try {
    // Server 1: write auth + support ticket
    const repo1 = createPersistenceRepository({ env: { PIK_ENV: "production" }, sqlClient });
    server1 = createPikHttpServer({ jwtSecret, repository: repo1, allowVerificationWebhook: true });
  await server1.ready();
  await new Promise((resolve) => server1.listen(0, "127.0.0.1", resolve));
  const base1 = `http://127.0.0.1:${server1.address().port}`;

  const reg = await (await fetch(`${base1}/api/v1/auth/register`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({
      email: "pg.persist@example.com",
      password: "Password123!",
      displayName: "PGUser",
      dateOfBirth: "1996-05-05",
    }),
  })).json();
  assert.ok(reg.data.accessToken);
  const tok1 = reg.data.accessToken;

  const ticket1 = await fetch(`${base1}/api/v1/support/tickets`, {
    method: "POST",
    headers: { "Content-Type": "application/json", Authorization: `Bearer ${tok1}` },
    body: JSON.stringify({ categorySlug: "bugs-feature-issues", subject: "Hydration check", description: "Must survive restart" }),
  });
  assert.equal(ticket1.status, 201);

  // Failed DB write must propagate as 503 PERSISTENCE_FAILED (never silent 201)
  sqlClient.setFailNextWrite(true);
  const failedWrite = await fetch(`${base1}/api/v1/support/tickets`, {
    method: "POST",
    headers: { "Content-Type": "application/json", Authorization: `Bearer ${tok1}` },
    body: JSON.stringify({ categorySlug: "bugs-feature-issues", subject: "Should fail", description: "IO error" }),
  });
  assert.equal(failedWrite.status, 503);

  server1.closeAllConnections?.();
  await new Promise((resolve) => server1.close(resolve));

  // Server 2: cold start against same SQL backing store -> must hydrate auth & support tickets!
  const repo2 = createPersistenceRepository({ env: { PIK_ENV: "production" }, sqlClient });
  server2 = createPikHttpServer({ jwtSecret, repository: repo2, allowVerificationWebhook: true });
  await server2.ready();
  await new Promise((resolve) => server2.listen(0, "127.0.0.1", resolve));
  const base2 = `http://127.0.0.1:${server2.address().port}`;

  const ticketsAfterRestart = await (await fetch(`${base2}/api/v1/support/tickets`, {
    headers: { Authorization: `Bearer ${tok1}` },
  })).json();
  assert.equal(ticketsAfterRestart.data.tickets.length, 1);
  assert.equal(ticketsAfterRestart.data.tickets[0].subject, "Hydration check");

  // External concurrent modification bumps version in DB -> Server 2 detects VERSION_CONFLICT -> HTTP 409
  const supportKey = "support:snapshot";
  sqlClient.records.get(supportKey).version += 5;
  const conflictRes = await fetch(`${base2}/api/v1/support/tickets`, {
    method: "POST",
    headers: { "Content-Type": "application/json", Authorization: `Bearer ${tok1}` },
    body: JSON.stringify({ categorySlug: "bugs-feature-issues", subject: "Concurrent", description: "Conflict" }),
  });
  assert.equal(conflictRes.status, 409);

  server2.closeAllConnections?.();
  await new Promise((resolve) => server2.close(resolve));
  } finally {
    server1?.closeAllConnections?.();
    server1?.close?.();
    server2?.closeAllConnections?.();
    server2?.close?.();
  }
});

test("Supabase PostgREST adapter refuses fake transactions, persists over HTTP, and health check reports 503 when DB unreachable", async () => {
  const rows = [];
  const fakeSupabase = http.createServer((req, res) => {
    const chunks = [];
    req.on("data", (c) => chunks.push(c));
    req.on("end", () => {
      if (req.method === "POST") {
        const body = JSON.parse(Buffer.concat(chunks).toString("utf8"));
        rows.push(body);
        res.writeHead(201, { "Content-Type": "application/json" });
        return res.end(JSON.stringify([{ version: 1, schema_version: 1 }]));
      }
      if (req.method === "PATCH") {
        res.writeHead(200, { "Content-Type": "application/json" });
        return res.end(JSON.stringify([{ version: 2, schema_version: 1 }]));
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

    // Must NOT claim PostgREST is transactional without an explicit DB RPC
    await assert.rejects(
      () => repo.withTransaction(async () => {}),
      /TRANSACTION_NOT_SUPPORTED_ON_POSTGREST/,
    );

    const server = createPikHttpServer({ jwtSecret: "secret-32-bytes-minimum-test-key", repository: repo });
    await server.ready();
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
    assert.equal(rows.length, 1);
    assert.equal(rows[0].domain, "support");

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

test(
  "Live PostgreSQL disposable database integration test (runs when DATABASE_URL is configured)",
  { skip: !process.env.DATABASE_URL ? "DATABASE_URL not configured on this host (live Postgres unavailable)" : false },
  async () => {
    const fs = await import("node:fs");
    const pgMod = await import("pg");
    const Pool = pgMod.default?.Pool ?? pgMod.Pool;
    const pool = new Pool({ connectionString: process.env.DATABASE_URL });
    try {
      const repo = createPersistenceRepository({ env: { PIK_ENV: "production", DATABASE_URL: process.env.DATABASE_URL }, sqlClient: pool });
      const migrationsDir = path.resolve(import.meta.dirname, "../../supabase/migrations");
      const upSql = fs.readFileSync(path.join(migrationsDir, "0010_runtime_domain_tables.sql"), "utf8");
      const downSql = fs.readFileSync(path.join(migrationsDir, "0010_runtime_domain_tables_rollback.sql"), "utf8");
      await repo.withTransaction(async (client) => {
        await client.query(upSql);
      });
      await repo.hydrate();
      const health = await repo.checkHealthStatus();
      assert.equal(health.connected, true);

      // Verify real SQL insert, optimistic concurrency, and hydration across restart
      await repo.pgAdapter.upsertDomainRecord("support", "snapshot", { tickets: [["t-live", { id: "t-live" }]] });
      await assert.rejects(
        () => repo.pgAdapter.upsertDomainRecord("support", "snapshot", { tickets: [] }, 999),
        /VERSION_CONFLICT/,
      );
      const repo2 = createPersistenceRepository({ env: { PIK_ENV: "production", DATABASE_URL: process.env.DATABASE_URL }, sqlClient: pool });
      await repo2.hydrate();
      assert.equal(repo2.loadSupportSnapshot().tickets.get("t-live").id, "t-live");

      // Also verify real relational SQL tables (users, conversations, encrypted_messages, financial_expenses, shares) + ROLLBACK against live Postgres 16
      await repo.withTransaction(async (client) => {
        await client.query(`
          CREATE TABLE IF NOT EXISTS users (id TEXT PRIMARY KEY, email_hash TEXT UNIQUE, password_hash TEXT, age_eligible_18_plus BOOLEAN NOT NULL DEFAULT FALSE, account_status TEXT NOT NULL DEFAULT 'ACTIVE', preferred_timezone TEXT NOT NULL DEFAULT 'Asia/Kolkata', preferred_currency CHAR(3) NOT NULL DEFAULT 'INR', created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(), updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW(), deleted_at TIMESTAMPTZ);
          CREATE TABLE IF NOT EXISTS user_sessions (id TEXT PRIMARY KEY, user_id TEXT NOT NULL, device_id TEXT NOT NULL, device_label TEXT NOT NULL, refresh_token_hash TEXT NOT NULL, token_family_id TEXT NOT NULL, is_revoked BOOLEAN NOT NULL DEFAULT FALSE, last_active_at TIMESTAMPTZ NOT NULL DEFAULT NOW(), expires_at TIMESTAMPTZ NOT NULL, created_at TIMESTAMPTZ NOT NULL DEFAULT NOW());
          CREATE TABLE IF NOT EXISTS consent_records (user_id TEXT NOT NULL, consent_scope TEXT NOT NULL, granted BOOLEAN NOT NULL, policy_version TEXT NOT NULL, updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW(), PRIMARY KEY (user_id, consent_scope));
          CREATE TABLE IF NOT EXISTS user_profiles (user_id TEXT PRIMARY KEY, username TEXT UNIQUE NOT NULL, display_name TEXT NOT NULL, bio TEXT NOT NULL DEFAULT '', city TEXT NOT NULL DEFAULT '', profession TEXT, interests TEXT[] NOT NULL DEFAULT ARRAY[]::TEXT[], friends_mode_enabled BOOLEAN NOT NULL DEFAULT TRUE, dating_mode_enabled BOOLEAN NOT NULL DEFAULT FALSE, casual_mode_enabled BOOLEAN NOT NULL DEFAULT FALSE, updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW());
          CREATE TABLE IF NOT EXISTS conversations (id TEXT PRIMARY KEY, conversation_type TEXT NOT NULL, mode_context TEXT NOT NULL, created_by TEXT NOT NULL, created_at TIMESTAMPTZ NOT NULL DEFAULT NOW());
          CREATE TABLE IF NOT EXISTS conversation_members (conversation_id TEXT NOT NULL, user_id TEXT NOT NULL, role TEXT NOT NULL DEFAULT 'MEMBER', joined_at TIMESTAMPTZ NOT NULL DEFAULT NOW(), PRIMARY KEY (conversation_id, user_id));
          CREATE TABLE IF NOT EXISTS encrypted_messages (id TEXT PRIMARY KEY, conversation_id TEXT NOT NULL, sender_id TEXT NOT NULL, client_idempotency_key TEXT NOT NULL, sequence_number BIGINT NOT NULL, ciphertext_b64 TEXT NOT NULL, message_kind TEXT NOT NULL, delivery_state TEXT NOT NULL DEFAULT 'SENT', created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(), UNIQUE (conversation_id, client_idempotency_key));
          CREATE TABLE IF NOT EXISTS financial_expenses (id TEXT PRIMARY KEY, connection_id TEXT NOT NULL, payer_id TEXT NOT NULL, total_amount NUMERIC(12,2) NOT NULL, currency CHAR(3) NOT NULL DEFAULT 'INR', category TEXT NOT NULL, mutual_agreement_confirmed BOOLEAN NOT NULL DEFAULT FALSE, idempotency_key TEXT UNIQUE NOT NULL, created_at TIMESTAMPTZ NOT NULL DEFAULT NOW());
          CREATE TABLE IF NOT EXISTS financial_expense_shares (expense_id TEXT NOT NULL, participant_id TEXT NOT NULL, share_amount NUMERIC(12,2) NOT NULL, is_settled BOOLEAN NOT NULL DEFAULT FALSE, PRIMARY KEY (expense_id, participant_id));
          CREATE TABLE IF NOT EXISTS support_tickets (id TEXT PRIMARY KEY, ticket_number TEXT UNIQUE NOT NULL, requester_user_id TEXT NOT NULL, category_id TEXT NOT NULL, subject TEXT NOT NULL, description TEXT NOT NULL DEFAULT '', status TEXT NOT NULL, priority TEXT NOT NULL, created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(), updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW());
        `);
      });

      await repo.relationalRepos.saveAuthRelational({
        usersById: new Map([["u-live-1", { userId: "u-live-1", email: "live@pik.in", ageEligible18Plus: true }]]),
        sessionsById: new Map([["s-live-1", { sessionId: "s-live-1", userId: "u-live-1" }]]),
        consentsByUserId: new Map(),
      });
      await repo.relationalRepos.saveChatRelational({
        conversationsById: new Map([["c-live-1", { id: "c-live-1", members: ["u-live-1", "u-live-2"] }]]),
        messages: [{ id: "m-live-1", conversationId: "c-live-1", senderId: "u-live-1", clientIdempotencyKey: "k-live-1", sequenceNumber: 1, ciphertextB64: "ZW5j" }],
      });

      // Verify real SQL ROLLBACK on mid-transaction error
      await assert.rejects(
        () =>
          repo.withTransaction(async (client) => {
            await client.query(`INSERT INTO support_tickets (id, ticket_number, requester_user_id, category_id, subject, description, status, priority) VALUES ('t-rb', 'PIK-RB-1', 'u-live-1', 'other', 'Should rollback', '', 'OPEN', 'NORMAL')`);
            throw new Error("forced_pg_rollback");
          }),
        /forced_pg_rollback/,
      );

      const relHydrated = await repo2.relationalRepos.hydrateRelationalDomains();
      assert.equal(relHydrated.usersCount, 1);
      assert.equal(relHydrated.messagesCount, 1);
      assert.equal(relHydrated.ticketsCount, 0); // Rolled-back ticket did not persist

      // Verify repo3 cold-starts and hydrates domain snapshots purely from relational PostgreSQL tables (even when pik_domain_records has no auth/chat snapshots)
      const repo3 = createPersistenceRepository({ env: { PIK_ENV: "production", DATABASE_URL: process.env.DATABASE_URL }, sqlClient: pool });
      await repo3.hydrate();
      assert.equal(repo3.loadAuthSnapshot().usersById.get("u-live-1").email, "live@pik.in");
      assert.equal(repo3.loadChatSnapshot().messages.length, 1);
      assert.equal(repo3.loadChatSnapshot().conversationsById.get("c-live-1").members.length, 2);

      // Rollback 0010 cleanly
      await repo.pgAdapter.rollbackMigration(path.join(migrationsDir, "0010_runtime_domain_tables_rollback.sql"));
      assert.ok(downSql.includes("DROP TABLE"));
    } finally {
      await pool.end();
    }
  },
);
