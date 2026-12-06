# PIK Feature Eligibility, User Levels, Entitlements & Internal Testing Architecture (`F-29`, `ADR-040`)

## 1. Five Independent Authorization Dimensions
Every feature access check evaluates these dimensions in strict order:
1. **Age & Safety Standing (Hard Gate)**: `ageEligible18Plus == true` and `accountStatus == ACTIVE`.
2. **Consent & Geography (Hard Gate)**: Required DPDP consent scope (e.g., `DISCOVERY_DATING`, `ANALYTICS_INSIGHTS`, `LOCATION_SHARING`) granted and feature enabled in user's region.
3. **Connection Mode & Couple Status**: Mode in `{FRIENDS, DATING, CASUAL}` and `isMutuallyConfirmedCouple` (for couple-only features like `DUO WALLET` splits or shared couple capsules).
4. **User Level & Progression**: Non-punitive `level >= minLevel` (earned from verified participation and kept promises).
5. **Subscription Tier**: `FREE` vs. `PIK_PLUS` (server-verified Play Billing receipt). **Payment never overrides Age, Safety, or Consent.**

## 2. Controlled Internal Testing Overrides
- Available **only** in `staging` for `isInternalTester == true` accounts.
- Overrides may unlock `minLevel`, `requiredTier`, or `mode` for QA exploration, are written to an immutable audit log, and **never** bypass `ageEligible18Plus` or `accountStatus == ACTIVE`.

## 3. Experience Ecosystem (10) & Celebrations (6) Coverage
- **10 Experiences**: `Parallel Universe` (entertainment-only), `Mystery Missions` (opt-in location), `Time Capsule` (mutual consent for shared), `Date Roulette`, `Human Bingo`, `Dream Board`, `Personality Arcade` (non-diagnostic), `City Secrets`, `Alternate Reality Calendar`, `The Human Museum`.
- **6 Celebrations (`Module Y`)**: `Festival Universe`, `Vibe & Belief Profile` (strictly separates `personal_belief`, `cultural_connection`, `celebration_preferences`), `Festive Style Studio`, `Festival Travel`, `Date & Activity Studio`, `Shared Memories & Goals`.
