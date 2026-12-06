package com.pik.domain.settings

data class AccessibilityPrefs(
    val highContrast: Boolean = false,
    val largeText: Boolean = false,
    val reduceMotion: Boolean = false,
)

data class AccountSettings(
    val notificationMode: String = "INSTANT",
    val readReceiptsEnabled: Boolean = true,
    val discoverableInFriends: Boolean = true,
    val discoverableInDating: Boolean = false,
    val discoverableInCasual: Boolean = false,
    val accessibility: AccessibilityPrefs = AccessibilityPrefs(),
)

data class RelationshipInsightSummary(
    val deterministicOnly: Boolean,
    val aiUsed: Boolean,
    val privateBalanceHint: String?,
    val disclaimer: String,
)

interface SettingsAndAnalyticsRepository {
    suspend fun getSettings(): Result<AccountSettings>
    suspend fun updateSettings(settings: AccountSettings): Result<AccountSettings>
    suspend fun exportDsarData(): Result<String>
    suspend fun fetchRelationshipInsights(
        analyticsConsentGranted: Boolean,
        viewerSentCount: Int,
        otherSentCount: Int,
    ): Result<RelationshipInsightSummary>
}
