import { createHmac, randomUUID, timingSafeEqual } from "node:crypto";

export function errorResponse(status, code, message, correlationId) {
  return {
    status,
    headers: { "X-Correlation-Id": correlationId },
    body: { error: { code, message, correlationId } },
  };
}

export function okResponse(status, data, correlationId) {
  return {
    status,
    headers: { "X-Correlation-Id": correlationId },
    body: { data, correlationId },
  };
}

/**
 * Verifies a Supabase HS256 JWT (REM-035) without trusting client-supplied authUser claims.
 */
export function verifySupabaseHs256Jwt(token, secret, nowSec = Math.floor(Date.now() / 1000)) {
  if (!token || !secret || typeof token !== "string") return null;
  const parts = token.split(".");
  if (parts.length !== 3) return null;
  const [headerB64, payloadB64, sigB64] = parts;

  let header;
  let payload;
  try {
    header = JSON.parse(Buffer.from(headerB64, "base64url").toString("utf8"));
    payload = JSON.parse(Buffer.from(payloadB64, "base64url").toString("utf8"));
  } catch {
    return null;
  }

  if (header?.alg !== "HS256" || !payload?.sub) return null;
  if (typeof payload.exp === "number" && payload.exp <= nowSec) return null;

  const expectedSig = createHmac("sha256", secret).update(`${headerB64}.${payloadB64}`).digest();
  let actualSig;
  try {
    actualSig = Buffer.from(sigB64, "base64url");
  } catch {
    return null;
  }
  if (actualSig.length !== expectedSig.length || !timingSafeEqual(actualSig, expectedSig)) {
    return null;
  }

  return {
    userId: payload.sub,
    role: payload.role,
    ageEligible18Plus: Boolean(payload.app_metadata?.age_18_plus ?? payload.ageEligible18Plus),
    claims: payload,
  };
}

export class SlidingWindowRateLimiter {
  constructor(maxRequests = 60, windowMs = 60_000) {
    this.maxRequests = maxRequests;
    this.windowMs = windowMs;
    this.buckets = new Map();
  }

  allow(key, nowMs = Date.now()) {
    const cutoff = nowMs - this.windowMs;
    const recent = (this.buckets.get(key) ?? []).filter((ts) => ts > cutoff);
    if (recent.length >= this.maxRequests) {
      this.buckets.set(key, recent);
      return false;
    }
    recent.push(nowMs);
    this.buckets.set(key, recent);
    return true;
  }
}

export class IdempotencyStore {
  constructor(ttlMs = 15 * 60_000, maxEntries = 5_000) {
    this.ttlMs = ttlMs;
    this.maxEntries = maxEntries;
    this.entries = new Map();
  }

  get(key, nowMs = Date.now()) {
    const entry = this.entries.get(key);
    if (!entry) return null;
    if (nowMs >= entry.expiresAtMs) {
      this.entries.delete(key);
      return null;
    }
    return entry.response;
  }

  set(key, response, nowMs = Date.now()) {
    if (this.entries.size >= this.maxEntries) {
      const oldestKey = this.entries.keys().next().value;
      if (oldestKey !== undefined) this.entries.delete(oldestKey);
    }
    this.entries.set(key, { response, expiresAtMs: nowMs + this.ttlMs });
  }
}

const defaultIdempotencyStore = new IdempotencyStore();
const MUTATING_HTTP_METHODS = new Set(["POST", "PUT", "PATCH", "DELETE"]);

/**
 * Zero-Trust request guard (AGENTS.md Section 4, ADR-018, REM-035):
 * Enforces correlation ID, authenticated user context (via verified JWT when jwtSecret is configured),
 * rate limiting, and header-level Idempotency-Key deduplication on mutations.
 */
export function withZeroTrustGuard(handler, { rateLimiter, jwtSecret, idempotencyStore = defaultIdempotencyStore } = {}) {
  function runGuarded(req, correlationId, user) {
    const method = String(req.method ?? "GET").toUpperCase();
    const idemKey = req.headers?.["idempotency-key"] || req.headers?.["Idempotency-Key"];
    if (idemKey && MUTATING_HTTP_METHODS.has(method)) {
      const cacheKey = `${user.userId}:${method}:${req.path ?? ""}:${String(idemKey)}`;
      const cached = idempotencyStore.get(cacheKey, req.nowMs);
      if (cached) {
        return {
          ...cached,
          headers: { ...(cached.headers ?? {}), "X-Correlation-Id": correlationId, "X-Idempotency-Replayed": "true" },
        };
      }
      const res = handler(req, { correlationId, user });
      if (res && typeof res.then === "function") {
        return res.then((resolved) => {
          if (resolved && resolved.status >= 200 && resolved.status < 500) {
            idempotencyStore.set(cacheKey, resolved, req.nowMs);
          }
          return resolved;
        });
      }
      if (res && res.status >= 200 && res.status < 500) {
        idempotencyStore.set(cacheKey, res, req.nowMs);
      }
      return res;
    }

    return handler(req, { correlationId, user });
  }

  return (req) => {
    const correlationId = req.headers?.["x-correlation-id"] || randomUUID();
    let user = null;

    if (jwtSecret) {
      const authHeader = req.headers?.authorization || req.headers?.Authorization || "";
      const token = authHeader.startsWith("Bearer ") ? authHeader.slice(7).trim() : "";
      user = verifySupabaseHs256Jwt(token, jwtSecret, req.nowSec);
    } else {
      user = req.authUser;
    }

    if (!user?.userId) {
      return errorResponse(401, "UNAUTHORIZED", "Authentication required.", correlationId);
    }
    if (rateLimiter) {
      const allowed = rateLimiter.allow(user.userId, req.nowMs);
      if (allowed && typeof allowed.then === "function") {
        return allowed.then((ok) => {
          if (!ok) return errorResponse(429, "RATE_LIMITED", "Too many requests.", correlationId);
          return runGuarded(req, correlationId, user);
        });
      }
      if (!allowed) {
        return errorResponse(429, "RATE_LIMITED", "Too many requests.", correlationId);
      }
    }

    return runGuarded(req, correlationId, user);
  };
}
