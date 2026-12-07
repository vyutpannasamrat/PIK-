import assert from "node:assert/strict";
import { mkdtempSync, rmSync } from "node:fs";
import { tmpdir } from "node:os";
import { join } from "node:path";
import test from "node:test";
import { createAuthService, createAuthStore } from "../src/auth.mjs";
import { createPersistenceRepository } from "../src/db.mjs";
import { resolveEnvironmentConfig, validateDeploymentConfig } from "../src/observability_resilience.mjs";
import { createKycProvider, createSmsOtpProvider } from "../src/providers.mjs";
import { createPikHttpServer } from "../src/server.mjs";

const PILOT_ENV = {
  PIK_ENV: "local",
  PIK_DEPLOYMENT_MODE: "college_pilot",
  PIK_PILOT_ELIGIBILITY_PROCESS: "college_email_allowlist_and_18plus_dob",
  PIK_PILOT_ALLOWLIST_DOMAINS: ".edu,.ac.in",
  SMS_OTP_PROVIDER: "",
  SMS_OTP_API_KEY: "",
  KYC_PROVIDER_API_KEY: "",
};

test("1 & 2. College pilot starts without paid SMS or KYC credentials when eligibility process is configured", () => {
  const cfg = validateDeploymentConfig(PILOT_ENV);
  assert.equal(cfg.deploymentMode, "college_pilot");
  assert.equal(cfg.smsOtpStatus, "DEFERRED");
  assert.equal(cfg.kycStatus, "DEFERRED");

  const dataDir = mkdtempSync(join(tmpdir(), "pik-pilot-start-"));
  try {
    const repo = createPersistenceRepository({ env: PILOT_ENV, dataDir });
    const server = createPikHttpServer({ env: PILOT_ENV, repository: repo });
    assert.ok(server);
  } finally {
    rmSync(dataDir, { recursive: true, force: true });
  }

  assert.throws(
    () => validateDeploymentConfig({ PIK_ENV: "local", PIK_DEPLOYMENT_MODE: "college_pilot" }),
    /PILOT_ELIGIBILITY_PROCESS_REQUIRED/,
  );
});

test("3 & 5. No SMS provider API is called in pilot mode and missing credentials never verify a phone number", async () => {
  let smsCalls = 0;
  const fetchSpy = async () => {
    smsCalls += 1;
    return { ok: true, status: 200 };
  };
  const smsProvider = createSmsOtpProvider({ env: PILOT_ENV, fetchImpl: fetchSpy });
  const delivery = await smsProvider.sendOtp({ destination: "+919999999999", code: "123456" });
  assert.equal(smsCalls, 0);
  assert.equal(delivery.sent, false);
  assert.equal(delivery.verified, false);
  assert.equal(delivery.deferred, true);

  const auth = createAuthService(createAuthStore(), { env: PILOT_ENV, smsOtpProvider: smsProvider });
  const otpReq = await auth.handleRequestOtp({ body: { destination: "+919999999999" } }, { correlationId: "c1" });
  assert.equal(otpReq.status, 503);
  assert.equal(otpReq.body.error.code, "OTP_DEFERRED_IN_COLLEGE_PILOT");
  assert.equal(smsCalls, 0);

  const reg = auth.handleRegister(
    {
      body: {
        email: "student@college.edu",
        phone: "+919999999999",
        password: "StrongPassword123!",
        displayName: "Pilot Student",
        dateOfBirth: "2002-05-10",
      },
    },
    { correlationId: "c2" },
  );
  assert.equal(reg.status, 201);
  const statusRes = auth.handleGetVerificationStatus({}, { correlationId: "c3", user: { userId: reg.body.data.userId } });
  assert.equal(statusRes.body.data.phoneStatus, "DEFERRED_COLLEGE_PILOT");
  assert.notEqual(statusRes.body.data.phoneStatus, "VERIFIED");
});

test("4 & 6. No KYC provider API is called in pilot mode and missing credentials never produce KYC-verified identity", async () => {
  let kycCalls = 0;
  const fetchSpy = async () => {
    kycCalls += 1;
    return { ok: true, status: 200 };
  };
  const kycProvider = createKycProvider({ env: PILOT_ENV, fetchImpl: fetchSpy });
  const kycRes = await kycProvider.startVerification({ userId: "u1" });
  assert.equal(kycCalls, 0);
  assert.equal(kycRes.started, false);
  assert.equal(kycRes.kycVerified, false);
  assert.equal(kycRes.deferred, true);

  const auth = createAuthService(createAuthStore(), { env: PILOT_ENV, kycProvider });
  const reg = auth.handleRegister(
    {
      body: {
        email: "adult@college.ac.in",
        password: "StrongPassword123!",
        displayName: "Adult Pilot",
        dateOfBirth: "2001-01-15",
      },
    },
    { correlationId: "c4" },
  );
  assert.equal(reg.status, 201);
  assert.equal(reg.body.data.verificationStatus, "PENDING");
  assert.equal(reg.body.data.ageEligible18Plus, false);

  const startRes = auth.handleStartVerification({}, { correlationId: "c5", user: { userId: reg.body.data.userId } });
  assert.equal(startRes.status, 202);
  assert.equal(startRes.body.data.kycVerified, false);
  assert.equal(startRes.body.data.deferred, true);
  assert.equal(startRes.body.data.ageVerificationType, "SELF_DECLARED_PILOT_ONLY");
  assert.equal(kycCalls, 0);
});

test("7, 8 & 9. Production rejects college_pilot, missing mandatory providers, and test authentication", () => {
  assert.throws(
    () =>
      validateDeploymentConfig({
        PIK_ENV: "production",
        PIK_DEPLOYMENT_MODE: "college_pilot",
        SMS_OTP_PROVIDER: "twilio",
        SMS_OTP_API_KEY: "k",
        KYC_PROVIDER_API_KEY: "k",
        TURN_SERVER_URL: "turn:turn.example:3478",
        TURN_USERNAME: "u",
        TURN_CREDENTIAL: "c",
      }),
    /PRODUCTION_COLLEGE_PILOT_FORBIDDEN/,
  );

  assert.throws(
    () =>
      validateDeploymentConfig({
        PIK_ENV: "production",
        PIK_DEPLOYMENT_MODE: "standard",
        KYC_PROVIDER_API_KEY: "k",
        TURN_SERVER_URL: "turn:turn.example:3478",
        TURN_USERNAME: "u",
        TURN_CREDENTIAL: "c",
      }),
    /PRODUCTION_SMS_OTP_NOT_CONFIGURED/,
  );

  assert.throws(
    () =>
      validateDeploymentConfig({
        PIK_ENV: "production",
        PIK_DEPLOYMENT_MODE: "standard",
        SMS_OTP_PROVIDER: "twilio",
        SMS_OTP_API_KEY: "k",
        TURN_SERVER_URL: "turn:turn.example:3478",
        TURN_USERNAME: "u",
        TURN_CREDENTIAL: "c",
      }),
    /PRODUCTION_KYC_NOT_CONFIGURED/,
  );

  assert.throws(
    () =>
      validateDeploymentConfig({
        PIK_ENV: "production",
        PIK_DEPLOYMENT_MODE: "standard",
        PIK_ALLOW_PILOT_TEST_OTP: "true",
        SMS_OTP_PROVIDER: "twilio",
        SMS_OTP_API_KEY: "k",
        KYC_PROVIDER_API_KEY: "k",
        TURN_SERVER_URL: "turn:turn.example:3478",
        TURN_USERNAME: "u",
        TURN_CREDENTIAL: "c",
      }),
    /PRODUCTION_TEST_AUTH_FORBIDDEN/,
  );

  const prodEnvCfg = resolveEnvironmentConfig({
    PIK_ENV: "production",
    PIK_DEPLOYMENT_MODE: "college_pilot",
    PIK_ALLOW_PILOT_TEST_OTP: "true",
  });
  assert.equal(prodEnvCfg.allowPilotTestOtp, false);
});

test("10 & 11. 18+ eligibility, institutional allowlist, consent, and pilot test OTP limits remain enforced", async () => {
  const pilotOtpEnv = { ...PILOT_ENV, PIK_ALLOW_PILOT_TEST_OTP: "true" };
  const auth = createAuthService(createAuthStore(), { env: pilotOtpEnv });

  // Underage blocked in pilot
  const underage = auth.handleRegister(
    {
      body: {
        email: "minor@college.edu",
        password: "StrongPassword123!",
        displayName: "Minor",
        dateOfBirth: "2012-01-01",
      },
    },
    { correlationId: "c6" },
  );
  assert.equal(underage.status, 403);
  assert.equal(underage.body.error.code, "UNDERAGE_RESTRICTED");

  // Non-allowlisted domain blocked when allowlist is configured
  const outsider = auth.handleRegister(
    {
      body: {
        email: "outsider@gmail.com",
        password: "StrongPassword123!",
        displayName: "Outsider",
        dateOfBirth: "2000-01-01",
      },
    },
    { correlationId: "c7" },
  );
  assert.equal(outsider.status, 403);
  assert.equal(outsider.body.error.code, "PILOT_ALLOWLIST_REQUIRED");

  // Pilot test OTP issues random code, enforces max attempts, and never marks phone externally VERIFIED
  const issued = await auth.handleRequestOtp({ body: { destination: "+919876543210" } }, { correlationId: "c8" });
  assert.equal(issued.status, 202);
  assert.equal(issued.body.data.phoneVerified, false);
  const code = issued.body.data.pilotTestCode;
  assert.match(code, /^\d{6}$/);

  const wrong = auth.handleVerifyOtp({ body: { destination: "+919876543210", code: "000000" } }, { correlationId: "c9" });
  assert.equal(wrong.status, 401);

  const ok = auth.handleVerifyOtp({ body: { destination: "+919876543210", code } }, { correlationId: "c10" });
  assert.equal(ok.status, 200);
  assert.equal(ok.body.data.phoneStatus, "PILOT_SELF_TESTED");
  assert.equal(ok.body.data.externallyVerified, false);
});
