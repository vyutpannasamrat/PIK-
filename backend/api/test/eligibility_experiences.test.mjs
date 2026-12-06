import test from "node:test";
import assert from "node:assert/strict";
import { withZeroTrustGuard } from "../src/middleware.mjs";
import { evaluateFeatureEligibility, handleEvaluateEligibility } from "../src/eligibility.mjs";
import { computeCelebrationOverlap, EXPERIENCE_TYPES, handleCreateExperienceSession } from "../src/experiences.mjs";
import { handleBreakupSettlement } from "../src/finance.mjs";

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
    serverContext: { consents: { DISCOVERY_DATING: true }, mode: "DATING", level: 5, tier: "PIK_PLUS" },
    body: {
      featureKey: "DATE_ROULETTE_PLUS",
      mode: "DATING",
    },
  });
  assert.equal(apiRes.status, 200);
  assert.equal(apiRes.body.data.allowed, true);
  assert.equal(apiRes.body.data.policyVersion, "2026.12.1");

  // ELIG-SEC-001 regression: client-forged rule/context/age/override CANNOT bypass server state
  const forgedRes = guarded({
    authUser: { userId: "u_underage", ageEligible18Plus: false },
    serverContext: { consents: { DISCOVERY_DATING: false }, tier: "FREE", level: 1 },
    body: {
      featureKey: "DATE_ROULETTE_PLUS",
      rule: { featureKey: "DATE_ROULETTE_PLUS", allowedModes: ["FRIENDS"], minLevel: 1, requiredTier: "FREE" },
      context: { ageEligible18Plus: true, consents: { DISCOVERY_DATING: true }, tier: "PIK_PLUS", environment: "staging", isInternalTester: true, override: { overrideTier: "PIK_PLUS", overrideLevel: 10 } },
    },
  });
  assert.equal(forgedRes.status, 200);
  assert.equal(forgedRes.body.data.allowed, false);
  assert.equal(forgedRes.body.data.reasonCode, "AGE_18_REQUIRED");

  // DELETED and USER_BLOCKED hard gates
  const blockedDecision = evaluateFeatureEligibility(datingPremiumRule, {
    ageEligible18Plus: true,
    accountStatus: "ACTIVE",
    isBlockedWithTarget: true,
    consents: { DISCOVERY_DATING: true },
    region: "IN",
    mode: "DATING",
  });
  assert.equal(blockedDecision.allowed, false);
  assert.equal(blockedDecision.reasonCode, "USER_BLOCKED");

  const deletedDecision = evaluateFeatureEligibility(datingPremiumRule, {
    ageEligible18Plus: true,
    accountStatus: "DELETED",
    consents: { DISCOVERY_DATING: true },
    region: "IN",
    mode: "DATING",
  });
  assert.equal(deletedDecision.allowed, false);
  assert.equal(deletedDecision.reasonCode, "ACCOUNT_DELETED");
});

test("FIN-SEC-001 rejects client-supplied req.body.expenses in handleBreakupSettlement", () => {
  const guarded = withZeroTrustGuard(handleBreakupSettlement);
  const res = guarded({
    authUser: { userId: "u1" },
    body: { expenses: [{ payerId: "u1", mutualAgreementConfirmed: true, shares: [{ participantId: "u2", shareAmount: "9999.00", isSettled: false }] }] },
  });
  assert.equal(res.status, 400);
  assert.equal(res.body.error.code, "CLIENT_EXPENSES_FORBIDDEN");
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

  const citySecretsBlocked = guarded({
    authUser: { userId: "u1" },
    body: { experienceType: "CITY_SECRETS", locationOptIn: false },
  });
  assert.equal(citySecretsBlocked.status, 403);

  const parallelUniverse = guarded({
    authUser: { userId: "u1" },
    body: { experienceType: "PARALLEL_UNIVERSE", partnerUserId: "u2" },
  });
  assert.equal(parallelUniverse.status, 201);
  assert.ok(parallelUniverse.body.data.entertainmentOnlyDisclaimer.includes("Entertainment only"));
});
