import { randomUUID } from "node:crypto";
import { errorResponse, okResponse } from "./middleware.mjs";

export const EXPERIENCE_TYPES = new Set([
  "PARALLEL_UNIVERSE",
  "MYSTERY_MISSIONS",
  "TIME_CAPSULE",
  "DATE_ROULETTE",
  "HUMAN_BINGO",
  "DREAM_BOARD",
  "PERSONALITY_ARCADE",
  "CITY_SECRETS",
  "AR_CALENDAR",
  "HUMAN_MUSEUM",
]);

/**
 * MOD-0008: Jaccard preference overlap for Celebrations (Module Y).
 * Strictly operates on celebrationPreferences; personalBelief is NEVER used to filter or rank.
 */
export function computeCelebrationOverlap(prefsA = [], prefsB = []) {
  const setA = new Set(prefsA);
  const setB = new Set(prefsB);
  const union = new Set([...setA, ...setB]);
  if (union.size === 0) return 0;
  let intersection = 0;
  for (const item of setA) {
    if (setB.has(item)) intersection += 1;
  }
  return Number((intersection / union.size).toFixed(4));
}

export function handleCreateExperienceSession(req, { correlationId, user }) {
  const { experienceType, partnerUserId, mutualConsentConfirmed, locationOptIn, payload } = req.body ?? {};
  if (!EXPERIENCE_TYPES.has(experienceType)) {
    return errorResponse(400, "INVALID_EXPERIENCE_TYPE", "Unsupported experienceType.", correlationId);
  }
  if (experienceType === "TIME_CAPSULE" && partnerUserId && mutualConsentConfirmed !== true) {
    return errorResponse(403, "MUTUAL_CONSENT_REQUIRED", "Shared Time Capsules require mutual participant consent.", correlationId);
  }
  if (experienceType === "MYSTERY_MISSIONS" && payload?.isLocationBased && locationOptIn !== true) {
    return errorResponse(403, "LOCATION_OPT_IN_REQUIRED", "Location-based Mystery Missions must be explicitly opt-in.", correlationId);
  }

  return okResponse(
    201,
    {
      id: randomUUID(),
      experienceType,
      creatorUserId: user.userId,
      partnerUserId: partnerUserId ?? null,
      entertainmentOnlyDisclaimer:
        experienceType === "PARALLEL_UNIVERSE" || experienceType === "PERSONALITY_ARCADE"
          ? "Entertainment only — not a psychological diagnosis or compatibility prediction."
          : null,
    },
    correlationId,
  );
}
