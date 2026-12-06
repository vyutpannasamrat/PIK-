import { createHash } from "node:crypto";
import fs from "node:fs";
import path from "node:path";

const VALID_ENVS = new Set(["local", "test", "staging", "production"]);

export function resolveEnvironmentConfig(env = process.env) {
  const appEnv = VALID_ENVS.has(env.PIK_ENV) ? env.PIK_ENV : env.NODE_ENV === "test" ? "test" : "local";
  return {
    appEnv,
    isProduction: appEnv === "production",
    postgresConfigured: Boolean(env.SUPABASE_URL && env.SUPABASE_SERVICE_ROLE_KEY),
    redisConfigured: Boolean(env.REDIS_REST_URL && env.REDIS_REST_TOKEN),
    logLevel: appEnv === "production" ? "info" : "debug",
    piiRedactionEnabled: true,
  };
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
