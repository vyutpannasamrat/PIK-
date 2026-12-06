import assert from "node:assert/strict";
import { createHmac } from "node:crypto";
import { mkdtempSync, rmSync } from "node:fs";
import { tmpdir } from "node:os";
import { join } from "node:path";
import test from "node:test";
import { createPersistenceRepository } from "../src/db.mjs";
import { createPikHttpServer } from "../src/server.mjs";

function signStaffJwt(secret) {
  const header = Buffer.from(JSON.stringify({ alg: "HS256", typ: "JWT" })).toString("base64url");
  const payload = Buffer.from(
    JSON.stringify({ sub: "staff-1", staffId: "staff-1", staffRole: "SUPPORT_AGENT", exp: Math.floor(Date.now() / 1000) + 3600 }),
  ).toString("base64url");
  const sig = createHmac("sha256", secret).update(`${header}.${payload}`).digest("base64url");
  return `${header}.${payload}.${sig}`;
}

test("Closed-beta feedback requires informed consent, persists across restarts, and restricts listing to staff", async () => {
  const dataDir = mkdtempSync(join(tmpdir(), "pik-beta-fb-"));
  const jwtSecret = "pik-beta-fb-secret-32bytes-key!!";
  let server1;
  let server2;
  try {
    const repo1 = createPersistenceRepository({ env: {}, dataDir });
    server1 = createPikHttpServer({ jwtSecret, repository: repo1, allowVerificationWebhook: true });
    await server1.ready();
    await new Promise((resolve) => server1.listen(0, "127.0.0.1", resolve));
    const base1 = `http://127.0.0.1:${server1.address().port}`;

    const reg = await (await fetch(`${base1}/api/v1/auth/register`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ email: "beta.tester@pik.in", password: "Password123!", displayName: "Beta", dateOfBirth: "1995-01-01" }),
    })).json();
    const userTok = reg.data.accessToken;

    // Without consent -> 403
    const denied = await fetch(`${base1}/api/v1/beta/feedback`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${userTok}` },
      body: JSON.stringify({ betaConsentGranted: false, severity: "HIGH", category: "BUG", summary: "Test bug" }),
    });
    assert.equal(denied.status, 403);

    // With informed consent -> 201
    const created = await fetch(`${base1}/api/v1/beta/feedback`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${userTok}` },
      body: JSON.stringify({
        betaConsentGranted: true,
        severity: "HIGH",
        category: "MESSAGING",
        affectedFeature: "F-08",
        appVersion: "0.1.0-alpha",
        androidApiLevel: 36,
        summary: "Push notification delayed on background resume",
      }),
    });
    assert.equal(created.status, 201);

    // Non-staff user cannot list all beta feedback -> 403
    const nonStaffList = await fetch(`${base1}/api/v1/admin/beta/feedback`, {
      headers: { Authorization: `Bearer ${userTok}` },
    });
    assert.equal(nonStaffList.status, 403);

    server1.closeAllConnections?.();
    await new Promise((resolve) => server1.close(resolve));

    // Restart server2 -> staff retrieves persisted beta feedback
    const repo2 = createPersistenceRepository({ env: {}, dataDir });
    server2 = createPikHttpServer({ jwtSecret, repository: repo2 });
    await server2.ready();
    await new Promise((resolve) => server2.listen(0, "127.0.0.1", resolve));
    const base2 = `http://127.0.0.1:${server2.address().port}`;

    const staffList = await (await fetch(`${base2}/api/v1/admin/beta/feedback`, {
      headers: { Authorization: `Bearer ${signStaffJwt(jwtSecret)}` },
    })).json();
    assert.equal(staffList.data.feedback.length, 1);
    assert.equal(staffList.data.feedback[0].severity, "HIGH");
    assert.equal(staffList.data.feedback[0].androidApiLevel, 36);
  } finally {
    server1?.closeAllConnections?.();
    server1?.close?.();
    server2?.closeAllConnections?.();
    server2?.close?.();
    rmSync(dataDir, { recursive: true, force: true });
  }
});
