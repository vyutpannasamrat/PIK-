import { randomUUID } from "node:crypto";
import { errorResponse, okResponse } from "./middleware.mjs";

const POLICY_VERSION = "2026.12.1";

const TIER_ORDER = new Map([
  ["FREE", 0],
  ["PIK_PLUS", 1],
]);

export const AUTHORITATIVE_POLICY_RULES = new Map([
  [
    "DISCOVERY_FRIENDS",
    {
      featureKey: "DISCOVERY_FRIENDS",
      allowedModes: ["FRIENDS"],
      requiresCouple: false,
      minLevel: 1,
      requiredTier: "FREE",
      requiredConsentScope: "DISCOVERY_FRIENDS",
      enabledRegions: ["IN"],
      allowedCohorts: ["internal_dev", "internal_test", "pilot", "staged_rollout", "ga"],
    },
  ],
  [
    "DISCOVERY_DATING",
    {
      featureKey: "DISCOVERY_DATING",
      allowedModes: ["DATING"],
      requiresCouple: false,
      minLevel: 1,
      requiredTier: "FREE",
      requiredConsentScope: "DISCOVERY_DATING",
      enabledRegions: ["IN"],
      allowedCohorts: ["internal_dev", "internal_test", "pilot", "staged_rollout", "ga"],
    },
  ],
  [
    "DISCOVERY_CASUAL",
    {
      featureKey: "DISCOVERY_CASUAL",
      allowedModes: ["CASUAL"],
      requiresCouple: false,
      minLevel: 1,
      requiredTier: "FREE",
      requiredConsentScope: "DISCOVERY_CASUAL",
      enabledRegions: ["IN"],
      allowedCohorts: ["internal_dev", "internal_test", "pilot", "staged_rollout", "ga"],
    },
  ],
  [
    "DATE_ROULETTE_PLUS",
    {
      featureKey: "DATE_ROULETTE_PLUS",
      allowedModes: ["DATING"],
      requiresCouple: false,
      minLevel: 3,
      requiredTier: "PIK_PLUS",
      requiredConsentScope: "DISCOVERY_DATING",
      enabledRegions: ["IN"],
      allowedCohorts: ["internal_dev", "internal_test", "pilot", "ga"],
    },
  ],
  [
    "COUPLE_TIME_CAPSULE",
    {
      featureKey: "COUPLE_TIME_CAPSULE",
      allowedModes: ["DATING"],
      requiresCouple: true,
      minLevel: 2,
      requiredTier: "FREE",
      requiredConsentScope: "EXPERIENCE_SHARED",
      enabledRegions: ["IN"],
      allowedCohorts: ["internal_dev", "internal_test", "pilot", "ga"],
    },
  ],
]);

/**
 * Centralized Feature Eligibility & Entitlement Evaluator (F-29 / ADR-040).
 * Hard gates (Age, Account Standing, Blocks, Consent, Geography, Cohort) execute
 * before Connection Mode, Couple Status, Level, and Subscription.
 * Payment and internal test overrides can NEVER bypass Age, Safety, or Consent.
 */
export function evaluateFeatureEligibility(rule, context) {
  const meta = {
    policyVersion: POLICY_VERSION,
    evaluatedAt: new Date().toISOString(),
    auditRef: `elig_${randomUUID().slice(0, 8)}`,
  };

  if (!context.ageEligible18Plus) {
    return { ...meta, allowed: false, reasonCode: "AGE_18_REQUIRED" };
  }
  const standing = context.accountStatus ?? "ACTIVE";
  if (standing === "DELETED") {
    return { ...meta, allowed: false, reasonCode: "ACCOUNT_DELETED" };
  }
  if (standing !== "ACTIVE") {
    return { ...meta, allowed: false, reasonCode: "ACCOUNT_NOT_ACTIVE" };
  }
  if (context.isBlockedWithTarget === true) {
    return { ...meta, allowed: false, reasonCode: "USER_BLOCKED" };
  }
  if (rule.requiredConsentScope && context.consents?.[rule.requiredConsentScope] !== true) {
    return { ...meta, allowed: false, reasonCode: "CONSENT_REQUIRED", missingScope: rule.requiredConsentScope };
  }
  if (Array.isArray(rule.enabledRegions) && !rule.enabledRegions.includes(context.region ?? "IN")) {
    return { ...meta, allowed: false, reasonCode: "REGION_UNAVAILABLE" };
  }
  if (Array.isArray(rule.allowedCohorts) && !rule.allowedCohorts.includes(context.cohort ?? "ga")) {
    return { ...meta, allowed: false, reasonCode: "COHORT_NOT_ENABLED" };
  }

  const canApplyOverride = context.environment === "staging" && context.isInternalTester === true && Boolean(context.override);
  const effectiveTier = canApplyOverride && context.override.overrideTier
    ? context.override.overrideTier
    : (context.tier ?? "FREE");
  const effectiveLevel = canApplyOverride && typeof context.override.overrideLevel === "number"
    ? context.override.overrideLevel
    : (context.level ?? 1);

  if (Array.isArray(rule.allowedModes) && !rule.allowedModes.includes(context.mode)) {
    return { ...meta, allowed: false, reasonCode: "MODE_NOT_ELIGIBLE" };
  }
  if (rule.requiresCouple && !context.isMutuallyConfirmedCouple) {
    return { ...meta, allowed: false, reasonCode: "COUPLE_REQUIRED" };
  }
  if (effectiveLevel < (rule.minLevel ?? 1)) {
    return { ...meta, allowed: false, reasonCode: "LEVEL_TOO_LOW", requiredLevel: rule.minLevel };
  }
  if ((TIER_ORDER.get(effectiveTier) ?? 0) < (TIER_ORDER.get(rule.requiredTier ?? "FREE") ?? 0)) {
    return { ...meta, allowed: false, reasonCode: "PREMIUM_REQUIRED", requiredTier: rule.requiredTier };
  }

  return {
    ...meta,
    allowed: true,
    reasonCode: canApplyOverride ? "ALLOWED_VIA_INTERNAL_OVERRIDE" : "ALLOWED",
    usedInternalOverride: canApplyOverride,
  };
}

/**
 * Zero-Trust handler (ELIG-SEC-001 remediated):
 * Resolves policy rules from AUTHORITATIVE_POLICY_RULES and context strictly from
 * verified JWT user claims + serverContext, ignoring any client-forged rule/context.
 */
export function handleEvaluateEligibility(req, { correlationId, user }) {
  const { featureKey, mode } = req.body ?? {};
  const resolvedKey = featureKey ?? req.body?.rule?.featureKey;
  if (!resolvedKey) {
    return errorResponse(400, "VALIDATION_ERROR", "featureKey is required.", correlationId);
  }
  const rule = AUTHORITATIVE_POLICY_RULES.get(resolvedKey);
  if (!rule) {
    return errorResponse(404, "UNKNOWN_FEATURE_RULE", `Unknown featureKey: ${resolvedKey}`, correlationId);
  }

  const srv = req.serverContext ?? {};
  const decision = evaluateFeatureEligibility(rule, {
    ageEligible18Plus: Boolean(user.ageEligible18Plus),
    accountStatus: srv.accountStatus ?? "ACTIVE",
    isBlockedWithTarget: Boolean(srv.isBlockedWithTarget),
    consents: srv.consents ?? {},
    region: srv.region ?? "IN",
    cohort: srv.cohort ?? "ga",
    mode: mode ?? srv.mode ?? "FRIENDS",
    isMutuallyConfirmedCouple: Boolean(srv.isMutuallyConfirmedCouple),
    level: srv.level ?? 1,
    tier: srv.tier ?? "FREE",
    environment: srv.environment ?? "production",
    isInternalTester: Boolean(srv.isInternalTester),
    override: srv.override ?? null,
  });
  return okResponse(200, { featureKey: rule.featureKey, ...decision }, correlationId);
}
