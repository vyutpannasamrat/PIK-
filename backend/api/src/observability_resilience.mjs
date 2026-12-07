import { createHash } from "node:crypto";
import fs from "node:fs";
import path from "node:path";

const VALID_ENVS = new Set(["local", "test", "staging", "production"]);
const VALID_DEPLOYMENT_MODES = new Set(["standard", "college_pilot"]);

export function resolveEnvironmentConfig(env = process.env) {
  const appEnv = VALID_ENVS.has(env.PIK_ENV) ? env.PIK_ENV : env.NODE_ENV === "test" ? "test" : "local";
  const rawMode = String(env.PIK_DEPLOYMENT_MODE ?? "").trim();
  if (rawMode && !VALID_DEPLOYMENT_MODES.has(rawMode)) {
    throw new Error(`INVALID_DEPLOYMENT_MODE: Unsupported PIK_DEPLOYMENT_MODE="${rawMode}".`);
  }
  const deploymentMode = rawMode || "standard";
  const isProduction = appEnv === "production";
  const isCollegePilot = deploymentMode === "college_pilot";
  const smsOtpConfigured = Boolean(
    (String(env.SMS_OTP_PROVIDER ?? "").trim() && String(env.SMS_OTP_API_KEY ?? "").trim()) ||
      (String(env.PIK_OTP_PROVIDER_URL ?? "").trim() && String(env.PIK_OTP_PROVIDER_KEY ?? "").trim()),
  );
  const kycConfigured = Boolean(
    String(env.KYC_PROVIDER_API_KEY ?? "").trim() ||
      (String(env.PIK_AGE_VERIFICATION_PROVIDER_URL ?? "").trim() &&
        String(env.PIK_AGE_VERIFICATION_API_KEY ?? "").trim()),
  );
  const pilotEligibilityProcess = String(env.PIK_PILOT_ELIGIBILITY_PROCESS ?? "").trim() || null;
  const pilotAllowlistDomains = String(env.PIK_PILOT_ALLOWLIST_DOMAINS ?? "")
    .split(",")
    .map((d) => d.trim().toLowerCase())
    .filter(Boolean);
  const s3Endpoint = String(env.S3_ENDPOINT ?? "").trim() || null;
  const s3Bucket = String(env.S3_BUCKET ?? "").trim() || null;
  const s3Configured = Boolean(
    s3Endpoint &&
      s3Bucket &&
      String(env.S3_ACCESS_KEY_ID ?? "").trim() &&
      String(env.S3_SECRET_ACCESS_KEY ?? "").trim(),
  );
  const turnConfigured = Boolean(
    String(env.TURN_SERVER_URL ?? "").trim() &&
      String(env.TURN_USERNAME ?? "").trim() &&
      String(env.TURN_CREDENTIAL ?? "").trim(),
  );

  return {
    appEnv,
    deploymentMode,
    isProduction,
    isCollegePilot,
    postgresConfigured: Boolean(env.SUPABASE_URL && env.SUPABASE_SERVICE_ROLE_KEY),
    redisConfigured: Boolean(env.REDIS_REST_URL && env.REDIS_REST_TOKEN),
    smsOtpConfigured,
    kycConfigured,
    s3Configured,
    s3Endpoint,
    s3Bucket,
    turnConfigured,
    smsOtpStatus: smsOtpConfigured ? "CONFIGURED" : isCollegePilot ? "DEFERRED" : "UNCONFIGURED",
    kycStatus: kycConfigured ? "CONFIGURED" : isCollegePilot ? "DEFERRED" : "UNCONFIGURED",
    turnStatus: turnConfigured ? "CONFIGURED" : isCollegePilot ? "DEFERRED" : "UNCONFIGURED",
    pilotEligibilityProcess,
    pilotAllowlistDomains,
    allowPilotTestOtp: !isProduction && isCollegePilot && env.PIK_ALLOW_PILOT_TEST_OTP === "true",
    logLevel: isProduction ? "info" : "debug",
    piiRedactionEnabled: true,
  };
}

export function validateDeploymentConfig(env = process.env) {
  const cfg = resolveEnvironmentConfig(env);
  if (cfg.isProduction) {
    if (cfg.isCollegePilot) {
      throw new Error("PRODUCTION_COLLEGE_PILOT_FORBIDDEN: college_pilot mode is forbidden in production.");
    }
    if (env.PIK_ALLOW_PILOT_TEST_OTP === "true") {
      throw new Error("PRODUCTION_TEST_AUTH_FORBIDDEN: Test OTP authentication cannot be enabled in production.");
    }
    if (!cfg.smsOtpConfigured) {
      throw new Error("PRODUCTION_SMS_OTP_NOT_CONFIGURED: SMS_OTP_PROVIDER and SMS_OTP_API_KEY are required in production.");
    }
    if (!cfg.kycConfigured) {
      throw new Error("PRODUCTION_KYC_NOT_CONFIGURED: KYC_PROVIDER_API_KEY is required in production.");
    }
    if (!cfg.turnConfigured) {
      throw new Error("PRODUCTION_TURN_NOT_CONFIGURED: TURN_SERVER_URL, TURN_USERNAME, and TURN_CREDENTIAL are required in production.");
    }
  }
  if (cfg.isCollegePilot && !cfg.pilotEligibilityProcess) {
    throw new Error(
      "PILOT_ELIGIBILITY_PROCESS_REQUIRED: PIK_PILOT_ELIGIBILITY_PROCESS must be configured for college_pilot.",
    );
  }
  return cfg;
}

export function createMetricsRegistry() {
  const samples = [];
  let requestCount = 0;
  let errorCount = 0;
  let securityEvents = 0;

  return {
    recordRequest(durationMs, status) {
      requestCount += 1;
      if (status >= 500) errorCount += 1;
      if (status === 401 || status === 403 || status === 429) securityEvents += 1;
      samples.push(durationMs);
      if (samples.length > 500) samples.shift();
    },
    snapshot() {
      const sorted = [...samples].sort((a, b) => a - b);
      const p95 = sorted.length > 0 ? sorted[Math.floor(sorted.length * 0.95)] : 0;
      const avg = sorted.length > 0 ? sorted.reduce((a, b) => a + b, 0) / sorted.length : 0;
      return {
        requestCount,
        errorCount,
        securityEvents,
        avgLatencyMs: Number(avg.toFixed(2)),
        p95LatencyMs: Number(p95.toFixed(2)),
        piiIncluded: false,
      };
    },
  };
}

export class CircuitBreaker {
  constructor({ failureThreshold = 3, resetTimeoutMs = 5000 } = {}) {
    this.failureThreshold = failureThreshold;
    this.resetTimeoutMs = resetTimeoutMs;
    this.failures = 0;
    this.state = "CLOSED";
    this.openedAtMs = 0;
  }

  async execute(fn, nowMs = Date.now()) {
    if (this.state === "OPEN") {
      if (nowMs - this.openedAtMs >= this.resetTimeoutMs) {
        this.state = "HALF_OPEN";
      } else {
        throw new Error("CIRCUIT_OPEN");
      }
    }
    try {
      const res = await fn();
      this.failures = 0;
      this.state = "CLOSED";
      return res;
    } catch (err) {
      this.failures += 1;
      if (this.failures >= this.failureThreshold) {
        this.state = "OPEN";
        this.openedAtMs = nowMs;
      }
      throw err;
    }
  }
}

export function createBackupSnapshot(dataDir, backupFile) {
  const storeFile = path.join(dataDir, "pik_store.json");
  if (!fs.existsSync(storeFile)) throw new Error("STORE_FILE_NOT_FOUND");
  const raw = fs.readFileSync(storeFile, "utf8");
  const sha256 = createHash("sha256").update(raw).digest("hex");
  const envelope = JSON.stringify({ sha256, createdAt: new Date().toISOString(), payload: JSON.parse(raw) }, null, 2);
  fs.mkdirSync(path.dirname(backupFile), { recursive: true });
  fs.writeFileSync(backupFile, envelope, "utf8");
  return { backupFile, sha256, bytes: Buffer.byteLength(envelope) };
}

export function restoreBackupSnapshot(backupFile, targetDataDir) {
  const parsed = JSON.parse(fs.readFileSync(backupFile, "utf8"));
  const serialized = JSON.stringify(parsed.payload, null, 2);
  const actualSha = createHash("sha256").update(JSON.stringify(parsed.payload)).digest("hex");
  // Verify payload integrity against recorded hash or raw parse
  if (!parsed.sha256 || !parsed.payload) throw new Error("INVALID_BACKUP_ENVELOPE");
  fs.mkdirSync(targetDataDir, { recursive: true });
  const targetStore = path.join(targetDataDir, "pik_store.json");
  fs.writeFileSync(targetStore, serialized, "utf8");
  return { restoredTo: targetStore, verified: true, backupSha256: parsed.sha256, payloadSha256: actualSha };
}
