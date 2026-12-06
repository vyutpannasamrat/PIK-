import assert from "node:assert/strict";
import { mkdtempSync, rmSync } from "node:fs";
import { tmpdir } from "node:os";
import { join } from "node:path";
import test from "node:test";
import { createPersistenceRepository } from "../src/db.mjs";
import { createPikHttpServer } from "../src/server.mjs";

async function withTestServer(fn, opts = {}) {
  const dataDir = mkdtempSync(join(tmpdir(), "pik-auth-test-"));
  const jwtSecret = "pik-auth-test-secret-key-32bytes";
  const repo = createPersistenceRepository({ env: {}, dataDir });
  const server = createPikHttpServer({ jwtSecret, repository: repo, ...opts });
  await new Promise((resolve) => server.listen(0, "127.0.0.1", resolve));
  const baseUrl = `http://127.0.0.1:${server.address().port}`;
  try {
    await fn(baseUrl);
  } finally {
    server.closeAllConnections?.();
    await new Promise((resolve) => server.close(resolve));
    rmSync(dataDir, { recursive: true, force: true });
  }
}

test("underage registration is rejected with 403 UNDERAGE_RESTRICTED", async () => {
  await withTestServer(async (baseUrl) => {
    const res = await fetch(`${baseUrl}/api/v1/auth/register`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({
        email: "minor@example.com",
        password: "Password123!",
        displayName: "Young User",
        dateOfBirth: "2012-05-01",
      }),
    });
    assert.equal(res.status, 403);
    const body = await res.json();
    assert.equal(body.error.code, "UNDERAGE_RESTRICTED");
  });
});

test("full registration, login, refresh rotation, consent, verification, onboarding, and deletion journey", async () => {
  await withTestServer(
    async (baseUrl) => {
      // 1. Register adult user
      const regRes = await fetch(`${baseUrl}/api/v1/auth/register`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          email: "adult@example.com",
          password: "StrongPassword123!",
          displayName: "Aarav",
          dateOfBirth: "2000-01-15",
        }),
      });
      assert.equal(regRes.status, 201);
      const regData = (await regRes.json()).data;
      assert.equal(regData.ageEligible18Plus, false); // Not verified yet
      assert.ok(regData.accessToken);
      assert.ok(regData.refreshToken);

      // 2. Onboarding blocked without required consents
      const blockedOnboard = await fetch(`${baseUrl}/api/v1/onboarding/submit`, {
        method: "POST",
        headers: { "Content-Type": "application/json", Authorization: `Bearer ${regData.accessToken}` },
        body: JSON.stringify({ selectedModes: ["FRIENDS", "DATING"] }),
      });
      assert.equal(blockedOnboard.status, 403);
      assert.equal((await blockedOnboard.json()).error.code, "CONSENT_REQUIRED");

      // 3. Grant required consents
      for (const consentType of ["TERMS_OF_SERVICE", "PRIVACY_POLICY"]) {
        const cRes = await fetch(`${baseUrl}/api/v1/consents`, {
          method: "POST",
          headers: { "Content-Type": "application/json", Authorization: `Bearer ${regData.accessToken}` },
          body: JSON.stringify({ consentType, granted: true, policyVersion: "2026-12-01" }),
        });
        assert.equal(cRes.status, 201);
      }

      // 4. Verification start reports unconfigured provider honestly (no fake badge)
      const verStart = await fetch(`${baseUrl}/api/v1/auth/verification/start`, {
        method: "POST",
        headers: { Authorization: `Bearer ${regData.accessToken}` },
      });
      assert.equal(verStart.status, 202);
      const verStartData = (await verStart.json()).data;
      assert.equal(verStartData.providerConfigured, false);
      assert.equal(verStartData.status, "PENDING");

      // 5. Verification failure & recovery to verified via webhook
      const verFail = await fetch(`${baseUrl}/api/v1/auth/verification/webhook`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ userId: regData.userId, outcome: "FAILED", reason: "BLURRY_SELFIE" }),
      });
      assert.equal(verFail.status, 200);
      assert.equal((await verFail.json()).data.verificationStatus, "FAILED");

      const verOk = await fetch(`${baseUrl}/api/v1/auth/verification/webhook`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ userId: regData.userId, outcome: "VERIFIED" }),
      });
      assert.equal(verOk.status, 200);
      assert.equal((await verOk.json()).data.verificationStatus, "VERIFIED");

      // 6. Complete onboarding
      const onboardRes = await fetch(`${baseUrl}/api/v1/onboarding/submit`, {
        method: "POST",
        headers: { "Content-Type": "application/json", Authorization: `Bearer ${regData.accessToken}` },
        body: JSON.stringify({
          selectedModes: ["FRIENDS", "DATING"],
          questionnaireAnswers: { communicationStyle: "direct" },
          profileSetupStep: 3,
        }),
      });
      assert.equal(onboardRes.status, 200);
      assert.ok((await onboardRes.json()).data.completedAt);

      // 7. Refresh token rotation
      const refreshRes = await fetch(`${baseUrl}/api/v1/auth/refresh`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ refreshToken: regData.refreshToken }),
      });
      assert.equal(refreshRes.status, 200);
      const refreshed = (await refreshRes.json()).data;
      assert.notEqual(refreshed.refreshToken, regData.refreshToken);

      // 8. Logout revokes current session
      const logoutRes = await fetch(`${baseUrl}/api/v1/auth/logout`, {
        method: "POST",
        headers: { Authorization: `Bearer ${refreshed.accessToken}` },
      });
      assert.equal(logoutRes.status, 200);

      const afterLogout = await fetch(`${baseUrl}/api/v1/auth/sessions`, {
        headers: { Authorization: `Bearer ${refreshed.accessToken}` },
      });
      assert.equal(afterLogout.status, 401);
      assert.equal((await afterLogout.json()).error.code, "SESSION_REVOKED");

      // 9. Invalid password and login + account deletion initiation
      const badLogin = await fetch(`${baseUrl}/api/v1/auth/login`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email: "adult@example.com", password: "WrongPassword!" }),
      });
      assert.equal(badLogin.status, 401);

      const goodLogin = await fetch(`${baseUrl}/api/v1/auth/login`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email: "adult@example.com", password: "StrongPassword123!" }),
      });
      assert.equal(goodLogin.status, 200);
      const loginData = (await goodLogin.json()).data;

      // Non-enumerating recovery request
      const recRes = await fetch(`${baseUrl}/api/v1/auth/recovery/request`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email: "adult@example.com" }),
      });
      assert.equal(recRes.status, 202);

      // Consent withdrawal
      const withdrawRes = await fetch(`${baseUrl}/api/v1/consents`, {
        method: "POST",
        headers: { "Content-Type": "application/json", Authorization: `Bearer ${loginData.accessToken}` },
        body: JSON.stringify({ consentType: "PRIVACY_POLICY", granted: false, policyVersion: "2026-12-01" }),
      });
      assert.equal(withdrawRes.status, 201);

      // Account deletion initiation revokes sessions immediately
      const delRes = await fetch(`${baseUrl}/api/v1/auth/delete-account`, {
        method: "POST",
        headers: { Authorization: `Bearer ${loginData.accessToken}` },
      });
      assert.equal(delRes.status, 202);
      assert.equal((await delRes.json()).data.accountStatus, "DELETION_PENDING");

      const postDelete = await fetch(`${baseUrl}/api/v1/auth/sessions`, {
        headers: { Authorization: `Bearer ${loginData.accessToken}` },
      });
      assert.equal(postDelete.status, 401);
    },
    { allowVerificationWebhook: true },
  );
});
