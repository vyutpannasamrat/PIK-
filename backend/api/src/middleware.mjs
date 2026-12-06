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

/**
 * Zero-Trust request guard (AGENTS.md Section 4, ADR-018, REM-035):
 * Enforces correlation ID, authenticated user context (via verified JWT when jwtSecret is configured),
 * and rate limiting.
 */
export function withZeroTrustGuard(handler, { rateLimiter, jwtSecret } = {}) {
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
    if (rateLimiter && !rateLimiter.allow(user.userId, req.nowMs)) {
      return errorResponse(429, "RATE_LIMITED", "Too many requests.", correlationId);
    }
    return handler(req, { correlationId, user });
  };
}
