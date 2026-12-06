# Pik Feature Eligibility, User Levels & Entitlements (`F-29`, `ADR-040`)

## 1. Five Independent Authorization Dimensions
Evaluated in strict order by `FeatureEligibilityEvaluator.kt` and `eligibility.mjs`:
1. **Age & Safety Standing (Hard Gate)**: `ageEligible18Plus == true` AND `accountStanding == ACTIVE`.
2. **Consent & Geography (Hard Gate)**: Required DPDP consent (`DISCOVERY_DATING`, `ANALYTICS_INSIGHTS`, `LOCATION_SHARING`) granted AND user region enabled.
3. **Connection Mode & Couple Status**: `activeMode IN allowedModes` AND `isMutuallyConfirmedCouple` (for couple-only features).
4. **User Level**: Non-punitive `userLevel >= rule.minLevel`.
5. **Subscription Tier**: `FREE` vs. `PIK_PLUS` (server-verified Play Billing receipt).

> **Invariant**: Neither `PIK_PLUS` payment nor staging `internal_test_overrides` can **ever** bypass Age (`18+`), Safety Standing, or DPDP Consent.

## 2. Controlled Internal Testing Harness
- Available **only** in `staging` for `isInternalTester == true` accounts (`internal_test_overrides` table with expiry and admin audit trail).
- Enables QA to explore all 10 Experience Ecosystem concepts, 6 Celebrations sections, and level/tier-gated capabilities before the Product Owner finalizes commercial configuration.
