import { errorResponse, okResponse } from "./middleware.mjs";

const VALID_MODES = new Set(["FRIENDS", "DATING", "CASUAL"]);

function rankCandidateDeterministic(candidate, { mode, viewerCity, viewerProfession, locationOptIn }) {
  const shared = Array.isArray(candidate.sharedInterests) ? candidate.sharedInterests : [];
  const reasons = [`${mode} mode match`];
  let score = 0.5 + Math.min(shared.length, 5) * 0.1;
  if (shared.length > 0) reasons.push(`${shared.length} shared interest(s)`);

  if (viewerCity && candidate.city && candidate.city.toLowerCase() === viewerCity.toLowerCase()) {
    score += 0.15;
    reasons.push("Same city");
  }
  if (viewerProfession && candidate.profession && candidate.profession.toLowerCase() === viewerProfession.toLowerCase()) {
    score += 0.1;
    reasons.push("Same profession");
  }
  if (locationOptIn && typeof candidate.distanceKm === "number") {
    score += 0.1 / (1 + Math.max(0, candidate.distanceKm));
    reasons.push(`${candidate.distanceKm.toFixed(1)} km away`);
  }

  return {
    ...candidate,
    pulseScore: Number(score.toFixed(4)),
    explanation: reasons.join(" · "),
  };
}

/**
 * /api/v1/discovery — Enforces Model A 18+ gate, DPDP dating consent (REM-066),
 * block exclusion, strict mode isolation, cohort/location controls, and PikPulseRanker explanations.
 */
export function handleDiscoveryQuery(req, { correlationId, user }) {
  if (!user.ageEligible18Plus) {
    return errorResponse(403, "AGE_18_REQUIRED", "Verified 18+ eligibility required.", correlationId);
  }
  if (req.accountStatus && req.accountStatus !== "ACTIVE") {
    return errorResponse(403, "ACCOUNT_RESTRICTED", "Account is not eligible for discovery.", correlationId);
  }

  const mode = req.query?.mode;
  if (!VALID_MODES.has(mode)) {
    return errorResponse(400, "INVALID_MODE", "Mode must be FRIENDS, DATING, or CASUAL.", correlationId);
  }
  if (mode === "DATING" && req.consents?.DISCOVERY_DATING !== true) {
    return errorResponse(
      403,
      "CONSENT_REQUIRED",
      "Explicit DPDP consent for DATING discovery is required.",
      correlationId,
    );
  }
  if (mode === "CASUAL" && req.consents?.DISCOVERY_CASUAL === false) {
    return errorResponse(403, "CONSENT_REQUIRED", "Consent for CASUAL discovery is withdrawn.", correlationId);
  }

  const blocked = new Set(req.blockedUserIds ?? []);
  const locationOptIn = Boolean(req.locationOptIn);
  const maxDistanceKm = typeof req.maxDistanceKm === "number" ? req.maxDistanceKm : null;
  const sameProfessionOnly = Boolean(req.sameProfessionOnly);
  const viewerProfession = req.viewerProfession ?? null;
  const viewerCity = req.viewerCity ?? null;
  const searchQuery = String(req.searchQuery ?? "").trim().toLowerCase();
  const requiredCohort = req.cohort ?? null;

  const filtered = (req.candidates ?? []).filter((c) => {
    if (!c.ageEligible18Plus || blocked.has(c.userId) || c.userId === user.userId) return false;
    if (c.visibility === "HIDDEN") return false;
    if (c.accountStatus && c.accountStatus !== "ACTIVE") return false;
    if (requiredCohort && c.cohort && c.cohort !== requiredCohort) return false;
    if (mode === "FRIENDS" && !c.friendsEnabled) return false;
    if (mode === "DATING" && !c.datingEnabled) return false;
    if (mode === "CASUAL" && !c.casualEnabled) return false;
    if (sameProfessionOnly && viewerProfession && c.profession?.toLowerCase() !== viewerProfession.toLowerCase()) {
      return false;
    }
    if (locationOptIn && maxDistanceKm !== null && typeof c.distanceKm === "number" && c.distanceKm > maxDistanceKm) {
      return false;
    }
    if (searchQuery) {
      const hay = [c.displayName, c.city, c.profession, ...(c.sharedInterests ?? [])].join(" ").toLowerCase();
      if (!hay.includes(searchQuery)) return false;
    }
    return true;
  });

  const candidates = filtered
    .map((c) => rankCandidateDeterministic(c, { mode, viewerCity, viewerProfession, locationOptIn }))
    .sort((a, b) => b.pulseScore - a.pulseScore);

  return okResponse(200, { mode, candidates }, correlationId);
}
