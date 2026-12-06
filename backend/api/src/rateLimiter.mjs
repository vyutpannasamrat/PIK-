/**
 * Distributed rate limiter interface & Upstash/Redis REST adapter (SEC-03 / REM-012).
 * Falls back to in-memory SlidingWindowRateLimiter only when REDIS_REST_URL is not configured.
 */
export class RedisRestRateLimiter {
  constructor({ restUrl, restToken, maxRequests = 60, windowMs = 60_000, fetchImpl = fetch } = {}) {
    this.restUrl = restUrl;
    this.restToken = restToken;
    this.maxRequests = maxRequests;
    this.windowMs = windowMs;
    this.fetchImpl = fetchImpl;
  }

  async allow(key) {
    if (!this.restUrl || !this.restToken) {
      throw new Error("BLOCKED: REDIS_REST_URL and REDIS_REST_TOKEN must be provisioned.");
    }
    const windowBucket = Math.floor(Date.now() / this.windowMs);
    const redisKey = `pik:rl:${key}:${windowBucket}`;
    const res = await this.fetchImpl(`${this.restUrl}/pipeline`, {
      method: "POST",
      headers: {
        Authorization: `Bearer ${this.restToken}`,
        "Content-Type": "application/json",
      },
      body: JSON.stringify([
        ["INCR", redisKey],
        ["PEXPIRE", redisKey, this.windowMs, "NX"],
      ]),
    });
    if (!res.ok) return false;
    const body = await res.json();
    const count = Number(body?.[0]?.result ?? 0);
    return count <= this.maxRequests;
  }
}
