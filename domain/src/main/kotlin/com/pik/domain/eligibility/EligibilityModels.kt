package com.pik.domain.eligibility

import com.pik.domain.discovery.ConnectionMode
import com.pik.domain.safety.ConsentScope

enum class SubscriptionTier(val rank: Int) {
    FREE(0),
    PIK_PLUS(1),
}

enum class AccountStanding {
    ACTIVE,
    RESTRICTED,
    SUSPENDED,
}

data class FeatureAccessRule(
    val featureKey: String,
    val allowedModes: Set<ConnectionMode> = ConnectionMode.entries.toSet(),
    val requiresCouple: Boolean = false,
    val minLevel: Int = 1,
    val requiredTier: SubscriptionTier = SubscriptionTier.FREE,
    val requiredConsentScope: ConsentScope? = null,
    val enabledRegions: Set<String> = setOf("IN"),
)

data class InternalTestOverride(
    val overrideTier: SubscriptionTier? = null,
    val overrideLevel: Int? = null,
)

data class FeatureEligibilityContext(
    val ageEligible18Plus: Boolean,
    val accountStanding: AccountStanding = AccountStanding.ACTIVE,
    val grantedConsents: Set<ConsentScope> = emptySet(),
    val region: String = "IN",
    val activeMode: ConnectionMode = ConnectionMode.FRIENDS,
    val isMutuallyConfirmedCouple: Boolean = false,
    val userLevel: Int = 1,
    val subscriptionTier: SubscriptionTier = SubscriptionTier.FREE,
    val isStagingEnvironment: Boolean = false,
    val isInternalTester: Boolean = false,
    val testOverride: InternalTestOverride? = null,
)

data class EligibilityDecision(
    val allowed: Boolean,
    val reasonCode: String,
    val usedInternalOverride: Boolean = false,
)

interface EligibilityRepository {
    suspend fun evaluateServerEligibility(
        featureKey: String,
        activeMode: ConnectionMode,
    ): Result<EligibilityDecision>
}
