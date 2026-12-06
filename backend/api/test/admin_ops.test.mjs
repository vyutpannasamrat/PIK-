import assert from "node:assert/strict";
import { createHmac } from "node:crypto";
import { mkdtempSync, rmSync } from "node:fs";
import { tmpdir } from "node:os";
import { join } from "node:path";
import test from "node:test";
import { createPersistenceRepository } from "../src/db.mjs";
import { createPikHttpServer } from "../src/server.mjs";

function signUserJwt(sub, secret) {
  const header = Buffer.from(JSON.stringify({ alg: "HS256", typ: "JWT" })).toString("base64url");
  const payload = Buffer.from(
    JSON.stringify({ sub, exp: Math.floor(Date.now() / 1000) + 3600, ageEligible18Plus: true }),
  ).toString("base64url");
  const sig = createHmac("sha256", secret).update(`${header}.${payload}`).digest("base64url");
  return `${header}.${payload}.${sig}`;
}

test("admin console, least-privilege RBAC, moderation case + evidence + chained audit, and persistent support ops", async () => {
  const dataDir = mkdtempSync(join(tmpdir(), "pik-admin-ops-"));
  const jwtSecret = "pik-admin-ops-secret-32bytes-key";
  let server1;
  let server2;
  try {
    const repo1 = createPersistenceRepository({ env: {}, dataDir });
    server1 = createPikHttpServer({ jwtSecret, repository: repo1 });
    server1.adminOps.provisionStaff({ staffId: "st-sup-1", email: "support@pik.internal", displayName: "Sana Support", role: "SUPPORT_AGENT", password: "StaffPassword123!" });
    server1.adminOps.provisionStaff({ staffId: "st-mod-1", email: "mod@pik.internal", displayName: "Mira Mod", role: "MODERATOR", password: "StaffPassword123!" });
    server1.adminOps.provisionStaff({ staffId: "st-smod-1", email: "seniormod@pik.internal", displayName: "Kabir Senior", role: "SENIOR_MODERATOR", password: "StaffPassword123!" });
    server1.adminOps.provisionStaff({ staffId: "st-sec-1", email: "sec@pik.internal", displayName: "Vikram Sec", role: "SECURITY_ADMIN", password: "StaffPassword123!" });

    await new Promise((resolve) => server1.listen(0, "127.0.0.1", resolve));
    const baseUrl = `http://127.0.0.1:${server1.address().port}`;

    // 1. Admin console HTML served at /admin
    const htmlRes = await fetch(`${baseUrl}/admin`);
    assert.equal(htmlRes.status, 200);
    assert.ok((await htmlRes.text()).includes("Pik Internal Operations"));

    // 2. Staff logins
    const loginStaff = async (email) =>
      (await (await fetch(`${baseUrl}/api/v1/admin/auth/login`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email, password: "StaffPassword123!" }),
      })).json()).data.accessToken;

    const supportTok = await loginStaff("support@pik.internal");
    const modTok = await loginStaff("mod@pik.internal");
    const seniorModTok = await loginStaff("seniormod@pik.internal");
    const secTok = await loginStaff("sec@pik.internal");

    // 3. End user files a safety report and a support ticket
    const userTok = signUserJwt("user-1", jwtSecret);
    const repRes = await fetch(`${baseUrl}/api/v1/safety/reports`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${userTok}` },
      body: JSON.stringify({ targetUserId: "user-2", category: "HARASSMENT", description: "Abuse", evidenceRefs: ["ev-1.png"] }),
    });
    const modCaseId = (await repRes.json()).data.id;

    const supRes = await fetch(`${baseUrl}/api/v1/support/tickets`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${userTok}` },
      body: JSON.stringify({ categorySlug: "bugs-feature-issues", subject: "App issue", description: "Details" }),
    });
    const ticketId = (await supRes.json()).data.id;

    // 4. Least-privilege RBAC enforcement
    // Support agent cannot read moderation cases or suspend staff
    const supModAttempt = await fetch(`${baseUrl}/api/v1/admin/moderation/cases`, { headers: { Authorization: `Bearer ${supportTok}` } });
    assert.equal(supModAttempt.status, 403);

    // Junior moderator cannot issue consequential SUSPENDED decision
    const juniorSuspend = await fetch(`${baseUrl}/api/v1/admin/moderation/decide`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${modTok}` },
      body: JSON.stringify({ caseId: modCaseId, decision: "SUSPENDED" }),
    });
    assert.equal(juniorSuspend.status, 403);

    // 5. Senior moderator accesses evidence (logged + SHA-256), adds note, decides case
    const evRes = await fetch(`${baseUrl}/api/v1/admin/moderation/evidence?caseId=${modCaseId}`, {
      headers: { Authorization: `Bearer ${seniorModTok}` },
    });
    assert.equal(evRes.status, 200);
    assert.ok((await evRes.json()).data.integritySha256);

    assert.equal((await fetch(`${baseUrl}/api/v1/admin/moderation/notes`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${seniorModTok}` },
      body: JSON.stringify({ caseId: modCaseId, noteBody: "Reviewed evidence ev-1.png" }),
    })).status, 201);

    const decideRes = await fetch(`${baseUrl}/api/v1/admin/moderation/decide`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${seniorModTok}` },
      body: JSON.stringify({ caseId: modCaseId, decision: "SUSPENDED", rationale: "Confirmed harassment" }),
    });
    assert.equal(decideRes.status, 200);
    const decideData = (await decideRes.json()).data;
    assert.equal(decideData.case.decidedByStaffId, "st-smod-1");
    assert.ok(decideData.auditEntry.entryHash);

    // 6. Support agent assigns ticket & checks operational dashboard
    assert.equal((await fetch(`${baseUrl}/api/v1/admin/support/assign`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${supportTok}` },
      body: JSON.stringify({ ticketId }),
    })).status, 200);

    const dash = await (await fetch(`${baseUrl}/api/v1/admin/dashboard`, { headers: { Authorization: `Bearer ${supportTok}` } })).json();
    assert.equal(dash.data.piiExposed, false);
    assert.equal(dash.data.pendingSupportTickets, 1);

    // 7. Security admin suspends support agent -> supportTok immediately rejected; audit logs intact
    assert.equal((await fetch(`${baseUrl}/api/v1/admin/staff/suspend`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Authorization: `Bearer ${secTok}` },
      body: JSON.stringify({ targetStaffId: "st-sup-1" }),
    })).status, 200);

    const afterSuspend = await fetch(`${baseUrl}/api/v1/admin/support/tickets`, { headers: { Authorization: `Bearer ${supportTok}` } });
    assert.equal(afterSuspend.status, 401);

    const auditLogs = await (await fetch(`${baseUrl}/api/v1/admin/audit-logs`, { headers: { Authorization: `Bearer ${secTok}` } })).json();
    assert.ok(auditLogs.data.auditLogs.length >= 5);

    server1.closeAllConnections?.();
    await new Promise((resolve) => server1.close(resolve));

    // 8. Verify support ticket survives restart
    const repo2 = createPersistenceRepository({ env: {}, dataDir });
    server2 = createPikHttpServer({ jwtSecret, repository: repo2 });
    await new Promise((resolve) => server2.listen(0, "127.0.0.1", resolve));
    const secTok2 = await (async () =>
      (await (await fetch(`http://127.0.0.1:${server2.address().port}/api/v1/admin/auth/login`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email: "sec@pik.internal", password: "StaffPassword123!" }),
      })).json()).data.accessToken)();
    const dash2 = await (await fetch(`http://127.0.0.1:${server2.address().port}/api/v1/admin/dashboard`, { headers: { Authorization: `Bearer ${secTok2}` } })).json();
    assert.equal(dash2.data.pendingSupportTickets, 1);
    server2.closeAllConnections?.();
    await new Promise((resolve) => server2.close(resolve));
  } finally {
    server1?.closeAllConnections?.();
    server1?.close?.();
    server2?.closeAllConnections?.();
    server2?.close?.();
    rmSync(dataDir, { recursive: true, force: true });
  }
});
