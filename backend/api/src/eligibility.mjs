import { errorResponse, okResponse } from "./middleware.mjs";

const TIER_ORDER = new Map([
  ["FREE", 0],
  ["PIK_PLUS", 1],
]);

/**
 * 5-Dimension Feature Eligibility & Entitlement Evaluator (F-29 / ADR-040):
 * 1. Age & Safety (Hard Gate)
 * 2. Consent & Geography (Hard Gate)
 * 3. Connection Mode & Couple Status
 * 4. User Level
 * 5. Subscription Tier
 * Payment and internal test overrides can NEVER bypass Age, Safety, or Consent.
 */
export function evaluateFeatureEligibility(rule, context) {
  if (!context.ageEligible18Plus) {
    return { allowed: false, reasonCode: "AGE_18_REQUIRED" };
  }
  if ((context.accountStatus ?? "ACTIVE") !== "ACTIVE") {
    return { allowed: false, reasonCode: "ACCOUNT_NOT_ACTIVE" };
  }
  if (rule.requiredConsentScope && context.consents?.[rule.requiredConsentScope] !== true) {
    return { allowed: false, reasonCode: "CONSENT_REQUIRED", missingScope: rule.requiredConsentScope };
  }
  if (Array.isArray(rule.enabledRegions) && !rule.enabledRegions.includes(context.region ?? "IN")) {
    return { allowed: false, reasonCode: "REGION_UNAVAILABLE" };
  }

  const canApplyOverride = context.environment === "staging" && context.isInternalTester === true && Boolean(context.override);
  const effectiveTier = canApplyOverride && context.override.overrideTier
    ? context.override.overrideTier
    : (context.tier ?? "FREE");
  const effectiveLevel = canApplyOverride && typeof context.override.overrideLevel === "number"
    ? context.override.overrideLevel
    : (context.level ?? 1);

  if (Array.isArray(rule.allowedModes) && !rule.allowedModes.includes(context.mode)) {
    return { allowed: false, reasonCode: "MODE_NOT_ELIGIBLE" };
  }
  if (rule.requiresCouple && !context.isMutuallyConfirmedCouple) {
    return { allowed: false, reasonCode: "COUPLE_REQUIRED" };
  }
  if (effectiveLevel < (rule.minLevel ?? 1)) {
    return { allowed: false, reasonCode: "LEVEL_TOO_LOW", requiredLevel: rule.minLevel };
  }
  if ((TIER_ORDER.get(effectiveTier) ?? 0) < (TIER_ORDER.get(rule.requiredTier ?? "FREE") ?? 0)) {
    return { allowed: false, reasonCode: "PREMIUM_REQUIRED", requiredTier: rule.requiredTier };
  }

  return {
    allowed: true,
    reasonCode: canApplyOverride ? "ALLOWED_VIA_INTERNAL_OVERRIDE" : "ALLOWED",
    usedInternalOverride: canApplyOverride,
  };
}

export function handleEvaluateEligibility(req, { correlationId, user }) {
  const { rule, context } = req.body ?? {};
  if (!rule?.featureKey) {
    return errorResponse(400, "VALIDATION_ERROR", "rule.featureKey is required.", correlationId);
  }
  const decision = evaluateFeatureEligibility(rule, {
    ...context,
    ageEligible18Plus: user.ageEligible18Plus ?? context?.ageEligible18Plus,
  });
  return okResponse(200, { featureKey: rule.featureKey, ...decision }, correlationId);
}
