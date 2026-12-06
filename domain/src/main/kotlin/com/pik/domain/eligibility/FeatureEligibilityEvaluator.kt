package com.pik.domain.eligibility

/**
 * 5-Dimension Feature Eligibility Evaluator (F-29 / ADR-040).
 * Payment and staging-only internal test overrides NEVER bypass Age, Safety, or Consent.
 */
object FeatureEligibilityEvaluator {
    fun evaluate(rule: FeatureAccessRule, context: FeatureEligibilityContext): EligibilityDecision {
        if (!context.ageEligible18Plus) {
            return EligibilityDecision(allowed = false, reasonCode = "AGE_18_REQUIRED")
        }
        if (context.accountStanding != AccountStanding.ACTIVE) {
            return EligibilityDecision(allowed = false, reasonCode = "ACCOUNT_NOT_ACTIVE")
        }
        if (rule.requiredConsentScope != null && rule.requiredConsentScope !in context.grantedConsents) {
            return EligibilityDecision(allowed = false, reasonCode = "CONSENT_REQUIRED")
        }
        if (context.region !in rule.enabledRegions) {
            return EligibilityDecision(allowed = false, reasonCode = "REGION_UNAVAILABLE")
        }

        val canOverride = context.isStagingEnvironment && context.isInternalTester && context.testOverride != null
        val effectiveLevel = if (canOverride) context.testOverride?.overrideLevel ?: context.userLevel else context.userLevel
        val effectiveTier = if (canOverride) context.testOverride?.overrideTier ?: context.subscriptionTier else context.subscriptionTier

        if (context.activeMode !in rule.allowedModes) {
            return EligibilityDecision(allowed = false, reasonCode = "MODE_NOT_ELIGIBLE")
        }
        if (rule.requiresCouple && !context.isMutuallyConfirmedCouple) {
            return EligibilityDecision(allowed = false, reasonCode = "COUPLE_REQUIRED")
        }
        if (effectiveLevel < rule.minLevel) {
            return EligibilityDecision(allowed = false, reasonCode = "LEVEL_TOO_LOW")
        }
        if (effectiveTier.rank < rule.requiredTier.rank) {
            return EligibilityDecision(allowed = false, reasonCode = "PREMIUM_REQUIRED")
        }

        return EligibilityDecision(
            allowed = true,
            reasonCode = if (canOverride) "ALLOWED_VIA_INTERNAL_OVERRIDE" else "ALLOWED",
            usedInternalOverride = canOverride,
        )
    }
}
