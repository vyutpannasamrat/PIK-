import test from "node:test";
import assert from "node:assert/strict";
import { withZeroTrustGuard } from "../src/middleware.mjs";
import { evaluateFeatureEligibility, handleEvaluateEligibility } from "../src/eligibility.mjs";
import { computeCelebrationOverlap, EXPERIENCE_TYPES, handleCreateExperienceSession } from "../src/experiences.mjs";

test("F-29 Feature Eligibility enforces 5 dimensions and blocks payment/override from bypassing age or consent", () => {
  const datingPremiumRule = {
    featureKey: "DATE_ROULETTE_PLUS",
    allowedModes: ["DATING"],
    requiresCouple: false,
    minLevel: 3,
    requiredTier: "PIK_PLUS",
    requiredConsentScope: "DISCOVERY_DATING",
    enabledRegions: ["IN"],
  };

  // Payment + staging internal override CANNOT bypass 18+ age gate
  const underageOverride = evaluateFeatureEligibility(datingPremiumRule, {
    ageEligible18Plus: false,
    accountStatus: "ACTIVE",
    consents: { DISCOVERY_DATING: true },
    region: "IN",
    mode: "DATING",
    level: 1,
    tier: "PIK_PLUS",
    environment: "staging",
    isInternalTester: true,
    override: { overrideTier: "PIK_PLUS", overrideLevel: 10 },
  });
  assert.equal(underageOverride.allowed, false);
  assert.equal(underageOverride.reasonCode, "AGE_18_REQUIRED");

  // Payment CANNOT bypass DPDP consent
  const missingConsent = evaluateFeatureEligibility(datingPremiumRule, {
    ageEligible18Plus: true,
    accountStatus: "ACTIVE",
    consents: { DISCOVERY_DATING: false },
    region: "IN",
    mode: "DATING",
    level: 5,
    tier: "PIK_PLUS",
  });
  assert.equal(missingConsent.allowed, false);
  assert.equal(missingConsent.reasonCode, "CONSENT_REQUIRED");

  // Staging internal tester override unlocks level/tier when age, safety & consent pass
  const allowedTester = evaluateFeatureEligibility(datingPremiumRule, {
    ageEligible18Plus: true,
    accountStatus: "ACTIVE",
    consents: { DISCOVERY_DATING: true },
    region: "IN",
    mode: "DATING",
    level: 1,
    tier: "FREE",
    environment: "staging",
    isInternalTester: true,
    override: { overrideTier: "PIK_PLUS", overrideLevel: 5 },
  });
  assert.equal(allowedTester.allowed, true);
  assert.equal(allowedTester.usedInternalOverride, true);

  const guarded = withZeroTrustGuard(handleEvaluateEligibility);
  const apiRes = guarded({
    authUser: { userId: "u1", ageEligible18Plus: true },
    body: {
      rule: datingPremiumRule,
      context: { consents: { DISCOVERY_DATING: true }, mode: "DATING", level: 5, tier: "PIK_PLUS" },
    },
  });
  assert.equal(apiRes.status, 200);
  assert.equal(apiRes.body.data.allowed, true);
});

test("F-18 & F-19 cover all 10 Experience Ecosystem types, Time Capsule mutual consent, and MOD-0008 Jaccard overlap", () => {
  assert.equal(EXPERIENCE_TYPES.size, 10);
  assert.equal(computeCelebrationOverlap(["lights", "food"], ["food", "music"]), 0.3333);

  const guarded = withZeroTrustGuard(handleCreateExperienceSession);
  const sharedCapsuleBlocked = guarded({
    authUser: { userId: "u1" },
    body: { experienceType: "TIME_CAPSULE", partnerUserId: "u2", mutualConsentConfirmed: false },
  });
  assert.equal(sharedCapsuleBlocked.status, 403);

  const parallelUniverse = guarded({
    authUser: { userId: "u1" },
    body: { experienceType: "PARALLEL_UNIVERSE", partnerUserId: "u2" },
  });
  assert.equal(parallelUniverse.status, 201);
  assert.ok(parallelUniverse.body.data.entertainmentOnlyDisclaimer.includes("Entertainment only"));
});
