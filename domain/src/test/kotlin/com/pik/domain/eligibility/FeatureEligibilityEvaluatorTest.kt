package com.pik.domain.eligibility

import com.pik.domain.discovery.ConnectionMode
import com.pik.domain.safety.ConsentScope
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FeatureEligibilityEvaluatorTest {
    private val couplePremiumRule = FeatureAccessRule(
        featureKey = "COUPLE_BUCKET_LIST_PLUS",
        allowedModes = setOf(ConnectionMode.DATING),
        requiresCouple = true,
        minLevel = 3,
        requiredTier = SubscriptionTier.PIK_PLUS,
        requiredConsentScope = ConsentScope.DISCOVERY_DATING,
    )

    @Test
    fun `payment and internal override never bypass age or consent`() {
        val underage = FeatureEligibilityEvaluator.evaluate(
            couplePremiumRule,
            FeatureEligibilityContext(
                ageEligible18Plus = false,
                grantedConsents = setOf(ConsentScope.DISCOVERY_DATING),
                activeMode = ConnectionMode.DATING,
                isMutuallyConfirmedCouple = true,
                userLevel = 10,
                subscriptionTier = SubscriptionTier.PIK_PLUS,
                isStagingEnvironment = true,
                isInternalTester = true,
                testOverride = InternalTestOverride(SubscriptionTier.PIK_PLUS, 10),
            ),
        )
        assertFalse(underage.allowed)
        assertEquals("AGE_18_REQUIRED", underage.reasonCode)
    }

    @Test
    fun `staging tester override unlocks level and tier when hard gates pass`() {
        val allowed = FeatureEligibilityEvaluator.evaluate(
            couplePremiumRule,
            FeatureEligibilityContext(
                ageEligible18Plus = true,
                grantedConsents = setOf(ConsentScope.DISCOVERY_DATING),
                activeMode = ConnectionMode.DATING,
                isMutuallyConfirmedCouple = true,
                userLevel = 1,
                subscriptionTier = SubscriptionTier.FREE,
                isStagingEnvironment = true,
                isInternalTester = true,
                testOverride = InternalTestOverride(SubscriptionTier.PIK_PLUS, 5),
            ),
        )
        assertTrue(allowed.allowed)
        assertTrue(allowed.usedInternalOverride)
    }
}
