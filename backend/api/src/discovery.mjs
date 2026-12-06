import { errorResponse, okResponse } from "./middleware.mjs";

const VALID_MODES = new Set(["FRIENDS", "DATING", "CASUAL"]);

/**
 * /api/v1/discovery — Enforces Model A 18+ gate, block exclusion, and strict mode isolation.
 */
export function handleDiscoveryQuery(req, { correlationId, user }) {
  if (!user.ageEligible18Plus) {
    return errorResponse(403, "AGE_18_REQUIRED", "Verified 18+ eligibility required.", correlationId);
  }
  const mode = req.query?.mode;
  if (!VALID_MODES.has(mode)) {
    return errorResponse(400, "INVALID_MODE", "Mode must be FRIENDS, DATING, or CASUAL.", correlationId);
  }

  const blocked = new Set(req.blockedUserIds ?? []);
  const candidates = (req.candidates ?? []).filter((c) => {
    if (!c.ageEligible18Plus || blocked.has(c.userId) || c.userId === user.userId) return false;
    if (mode === "FRIENDS") return Boolean(c.friendsEnabled);
    if (mode === "DATING") return Boolean(c.datingEnabled);
    return Boolean(c.casualEnabled);
  });

  return okResponse(200, { mode, candidates }, correlationId);
}
