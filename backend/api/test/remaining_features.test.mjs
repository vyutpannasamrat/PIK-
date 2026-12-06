import assert from "node:assert/strict";
import { createHmac } from "node:crypto";
import { mkdtempSync, rmSync } from "node:fs";
import { tmpdir } from "node:os";
import { join } from "node:path";
import test from "node:test";
import { createPersistenceRepository } from "../src/db.mjs";
import { createPikHttpServer } from "../src/server.mjs";

function signJwt(sub, secret) {
  const header = Buffer.from(JSON.stringify({ alg: "HS256", typ: "JWT" })).toString("base64url");
  const payload = Buffer.from(
    JSON.stringify({ sub, exp: Math.floor(Date.now() / 1000) + 3600, ageEligible18Plus: true }),
  ).toString("base64url");
  const sig = createHmac("sha256", secret).update(`${header}.${payload}`).digest("base64url");
  return `${header}.${payload}.${sig}`;
}

async function withServer(fn) {
  const dataDir = mkdtempSync(join(tmpdir(), "pik-rem-test-"));
  const jwtSecret = "pik-rem-test-secret-32bytes-key";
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

test("deterministic analytics, promises, self-care achievements, settings, and DSAR export", async () => {
  await withServer(async (baseUrl, jwtSecret) => {
    const alice = signJwt("alice-1", jwtSecret);
    const bob = signJwt("bob-2", jwtSecret);

    // 1. Relationship Analytics (F-14) requires consent & has aiUsed=false
    const noConsent = await fetch(`${baseUrl}/api/v1/analytics/insights`, {
      headers: { Authorization: `Bearer ${alice}` },
    });
    assert.equal(noConsent.status, 403);

    const withConsent = await fetch(
      `${baseUrl}/api/v1/analytics/insights?analyticsConsent=true&viewerSentCount=2&otherSentCount=6`,
      { headers: { Authorization: `Bearer ${alice}` } },
    );
    assert.equal(withConsent.status, 200);
    const insights = (await withConsent.json()).data;
    assert.equal(insights.aiUsed, false);
    assert.equal(insights.deterministicOnly, true);
    assert.ok(insights.privateBalanceHint.includes("2 messages sent"));

    // 2. Promises: create -> partner accept -> complete
    const pRes = await fetch(`${baseUrl}/api/v1/promises/create`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice}` },
      body: JSON.stringify({ title: "Sunday evening call", partnerUserId: "bob-2", recurrenceRule: "WEEKLY" }),
    });
    assert.equal(pRes.status, 201);
    const promise = (await pRes.json()).data;

    const bobAccept = await fetch(`${baseUrl}/api/v1/promises/respond`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${bob}` },
      body: JSON.stringify({ promiseId: promise.id, action: "ACCEPT" }),
    });
    assert.equal(bobAccept.status, 200);
    assert.equal((await bobAccept.json()).data.status, "ACTIVE");

    const complete = await fetch(`${baseUrl}/api/v1/promises/respond`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice}` },
      body: JSON.stringify({ promiseId: promise.id, action: "COMPLETE" }),
    });
    assert.equal(complete.status, 200);
    assert.equal((await complete.json()).data.completed, true);

    // 3. Self-care & Achievements
    const habitRes = await fetch(`${baseUrl}/api/v1/selfcare/habits`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice}` },
      body: JSON.stringify({ title: "10-min journaling" }),
    });
    assert.equal(habitRes.status, 201);
    assert.equal((await habitRes.json()).data.achievements[0].code, "FIRST_SELFCARE_STEP");

    // 4. Settings + Accessibility + DSAR export
    const updSettings = await fetch(`${baseUrl}/api/v1/settings`, {
      method: "PUT",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${alice}` },
      body: JSON.stringify({ notificationMode: "QUIET", accessibility: { highContrast: true, largeText: true } }),
    });
    assert.equal(updSettings.status, 200);
    assert.equal((await updSettings.json()).data.accessibility.highContrast, true);

    const exportRes = await fetch(`${baseUrl}/api/v1/privacy/dsar/export`, {
      headers: { Authorization: `Bearer ${alice}` },
    });
    assert.equal(exportRes.status, 200);
    const exported = (await exportRes.json()).data;
    assert.equal(exported.habits.length, 1);
    assert.equal(exported.promises.length, 1);
  });
});
