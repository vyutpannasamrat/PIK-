import assert from "node:assert/strict";
import { createHmac } from "node:crypto";
import { mkdtempSync, rmSync } from "node:fs";
import { tmpdir } from "node:os";
import { join } from "node:path";
import test from "node:test";
import { createPersistenceRepository } from "../src/db.mjs";
import { createPikHttpServer } from "../src/server.mjs";

function signTestJwt(sub, secret) {
  const header = Buffer.from(JSON.stringify({ alg: "HS256", typ: "JWT" })).toString("base64url");
  const payload = Buffer.from(
    JSON.stringify({ sub, exp: Math.floor(Date.now() / 1000) + 3600, ageEligible18Plus: true }),
  ).toString("base64url");
  const sig = createHmac("sha256", secret).update(`${header}.${payload}`).digest("base64url");
  return `${header}.${payload}.${sig}`;
}

test("support tickets persist across server restarts via local durable repository", async () => {
  const dataDir = mkdtempSync(join(tmpdir(), "pik-db-test-"));
  const jwtSecret = "pik-test-secret-key-32bytes-minimum";
  const token = signTestJwt("user-persist-1", jwtSecret);
  try {
    const repo1 = createPersistenceRepository({ env: {}, dataDir });
    const server1 = createPikHttpServer({ jwtSecret, repository: repo1 });
    await new Promise((resolve) => server1.listen(0, "127.0.0.1", resolve));
    const port1 = server1.address().port;

    const healthRes = await fetch(`http://127.0.0.1:${port1}/api/v1/health`);
    assert.equal(healthRes.status, 200);
    const healthJson = await healthRes.json();
    assert.equal(healthJson.data.status, "ok");
    assert.equal(healthJson.data.persistenceMode, "local_durable_file_dev_only");
    assert.equal(typeof healthJson.data.redisConfigured, "boolean");

    const createRes = await fetch(`http://127.0.0.1:${port1}/api/v1/support/tickets`, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
        Authorization: `Bearer ${token}`,
      },
      body: JSON.stringify({
        categorySlug: "bugs-feature-issues",
        subject: "Persistence restart check",
        description: "Ensure ticket survives process restart.",
      }),
    });
    assert.equal(createRes.status, 201);
    const created = (await createRes.json()).data;

    await new Promise((resolve) => server1.close(resolve));

    const repo2 = createPersistenceRepository({ env: {}, dataDir });
    const server2 = createPikHttpServer({ jwtSecret, repository: repo2 });
    await new Promise((resolve) => server2.listen(0, "127.0.0.1", resolve));
    const port2 = server2.address().port;

    const listRes = await fetch(`http://127.0.0.1:${port2}/api/v1/support/tickets`, {
      headers: { Authorization: `Bearer ${token}` },
    });
    assert.equal(listRes.status, 200);
    const listJson = await listRes.json();
    assert.equal(listJson.data.tickets.length, 1);
    assert.equal(listJson.data.tickets[0].id, created.id);
    assert.equal(listJson.data.tickets[0].ticketNumber, created.ticketNumber);

    await new Promise((resolve) => server2.close(resolve));
  } finally {
    rmSync(dataDir, { recursive: true, force: true });
  }
});

test("repository withTransaction commits and rolls back cleanly", async () => {
  const dataDir = mkdtempSync(join(tmpdir(), "pik-tx-test-"));
  try {
    const repo = createPersistenceRepository({ env: {}, dataDir });
    const committed = await repo.withTransaction(async () => "ok");
    assert.equal(committed, "ok");
    await assert.rejects(
      () =>
        repo.withTransaction(async () => {
          throw new Error("boom");
        }),
      /boom/,
    );
  } finally {
    rmSync(dataDir, { recursive: true, force: true });
  }
});
