import { randomUUID } from "node:crypto";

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
 * Zero-Trust request guard (AGENTS.md Section 4 & ADR-018):
 * Enforces correlation ID, authenticated user context, and rate limiting.
 */
export function withZeroTrustGuard(handler, { rateLimiter } = {}) {
  return (req) => {
    const correlationId = req.headers?.["x-correlation-id"] || randomUUID();
    const user = req.authUser;
    if (!user?.userId) {
      return errorResponse(401, "UNAUTHORIZED", "Authentication required.", correlationId);
    }
    if (rateLimiter && !rateLimiter.allow(user.userId, req.nowMs)) {
      return errorResponse(429, "RATE_LIMITED", "Too many requests.", correlationId);
    }
    return handler(req, { correlationId, user });
  };
}
