import assert from "node:assert/strict";
import { createHmac } from "node:crypto";
import { mkdtempSync, rmSync } from "node:fs";
import { tmpdir } from "node:os";
import { join } from "node:path";
import test from "node:test";
import { createPersistenceRepository } from "../src/db.mjs";
import { CircuitBreaker, createBackupSnapshot, resolveEnvironmentConfig, restoreBackupSnapshot } from "../src/observability_resilience.mjs";
import { createPikHttpServer } from "../src/server.mjs";

function signJwt(sub, secret) {
  const header = Buffer.from(JSON.stringify({ alg: "HS256", typ: "JWT" })).toString("base64url");
  const payload = Buffer.from(
    JSON.stringify({ sub, exp: Math.floor(Date.now() / 1000) + 3600, ageEligible18Plus: true }),
  ).toString("base64url");
  const sig = createHmac("sha256", secret).update(`${header}.${payload}`).digest("base64url");
  return `${header}.${payload}.${sig}`;
}

test("backup and restore drill recovers persisted support and finance data", async () => {
  const dataDir1 = mkdtempSync(join(tmpdir(), "pik-bkp-src-"));
  const dataDir2 = mkdtempSync(join(tmpdir(), "pik-bkp-dst-"));
  const backupFile = join(dataDir2, "backup.json");
  const jwtSecret = "pik-backup-test-secret-32bytes";

  try {
    const repo1 = createPersistenceRepository({ env: {}, dataDir: dataDir1 });
    const server1 = createPikHttpServer({ jwtSecret, repository: repo1 });
    await new Promise((resolve) => server1.listen(0, "127.0.0.1", resolve));
    const base1 = `http://127.0.0.1:${server1.address().port}`;
    const tok = signJwt("alice-bkp", jwtSecret);

    const sup = await fetch(`${base1}/api/v1/support/tickets`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${tok}` },
      body: JSON.stringify({ categorySlug: "bugs-feature-issues", subject: "Backup check", description: "Restore verify" }),
    });
    assert.equal(sup.status, 201);

    const backupMeta = createBackupSnapshot(dataDir1, backupFile);
    assert.ok(backupMeta.sha256.length === 64);

    server1.closeAllConnections?.();
    await new Promise((resolve) => server1.close(resolve));

    const restoreMeta = restoreBackupSnapshot(backupFile, dataDir2);
    assert.equal(restoreMeta.verified, true);

    const repo2 = createPersistenceRepository({ env: {}, dataDir: dataDir2 });
    const server2 = createPikHttpServer({ jwtSecret, repository: repo2 });
    await new Promise((resolve) => server2.listen(0, "127.0.0.1", resolve));
    const base2 = `http://127.0.0.1:${server2.address().port}`;

    const restoredTickets = await (await fetch(`${base2}/api/v1/support/tickets`, {
      headers: { Authorization: `Bearer ${tok}` },
    })).json();
    assert.equal(restoredTickets.data.tickets.length, 1);
    assert.equal(restoredTickets.data.tickets[0].subject, "Backup check");

    server2.closeAllConnections?.();
    await new Promise((resolve) => server2.close(resolve));
  } finally {
    rmSync(dataDir1, { recursive: true, force: true });
    rmSync(dataDir2, { recursive: true, force: true });
  }
});

test("circuit breaker, environment config, and 50-request concurrency load test", async () => {
  const envCfg = resolveEnvironmentConfig({ PIK_ENV: "staging" });
  assert.equal(envCfg.appEnv, "staging");
  assert.equal(envCfg.piiRedactionEnabled, true);

  const cb = new CircuitBreaker({ failureThreshold: 2, resetTimeoutMs: 100 });
  await assert.rejects(() => cb.execute(async () => { throw new Error("fail-1"); }, 1000));
  await assert.rejects(() => cb.execute(async () => { throw new Error("fail-2"); }, 1010));
  await assert.rejects(() => cb.execute(async () => "ok", 1050), /CIRCUIT_OPEN/);
  const recovered = await cb.execute(async () => "ok", 1200);
  assert.equal(recovered, "ok");

  const dataDir = mkdtempSync(join(tmpdir(), "pik-load-"));
  const jwtSecret = "pik-load-test-secret-32bytes-key";
  try {
    const repo = createPersistenceRepository({ env: {}, dataDir });
    const server = createPikHttpServer({ jwtSecret, repository: repo });
    await new Promise((resolve) => server.listen(0, "127.0.0.1", resolve));
    const base = `http://127.0.0.1:${server.address().port}`;
    const tok = signJwt("load-user-1", jwtSecret);

    const t0 = performance.now();
    const responses = await Promise.all(
      Array.from({ length: 50 }, (_, i) =>
        fetch(`${base}/api/v1/finance/expenses`, {
          method: "POST",
          headers: { "Content-Type": "application/json", Authorization: `Bearer ${tok}` },
          body: JSON.stringify({
            connectionId: "load-conn",
            title: `Item ${i}`,
            totalAmount: "20.00",
            idempotencyKey: `load-k-${i}`,
            shares: [
              { participantId: "load-user-1", shareAmount: "10.00" },
              { participantId: "load-user-2", shareAmount: "10.00" },
            ],
          }),
        }),
      ),
    );
    const totalMs = performance.now() - t0;
    assert.ok(responses.every((r) => r.status === 201));

    const metricsRes = await (await fetch(`${base}/api/v1/metrics`)).json();
    console.log(
      `Concurrency load test (50 parallel requests): totalMs=${totalMs.toFixed(2)}, avgMs=${metricsRes.data.avgLatencyMs}, p95Ms=${metricsRes.data.p95LatencyMs}`,
    );
    assert.equal(metricsRes.data.requestCount, 50);
    assert.equal(metricsRes.data.errorCount, 0);

    server.closeAllConnections?.();
    await new Promise((resolve) => server.close(resolve));
  } finally {
    rmSync(dataDir, { recursive: true, force: true });
  }
});
