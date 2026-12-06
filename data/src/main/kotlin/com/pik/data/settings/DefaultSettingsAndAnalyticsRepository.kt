package com.pik.data.settings

import com.pik.core.network.AccessibilityPrefsDto
import com.pik.core.network.AccountSettingsDto
import com.pik.core.network.PikApiService
import com.pik.domain.settings.AccessibilityPrefs
import com.pik.domain.settings.AccountSettings
import com.pik.domain.settings.RelationshipInsightSummary
import com.pik.domain.settings.SettingsAndAnalyticsRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DefaultSettingsAndAnalyticsRepository @Inject constructor(
    private val apiService: PikApiService,
) : SettingsAndAnalyticsRepository {

    override suspend fun getSettings(): Result<AccountSettings> = runCatching {
        apiService.getSettings().data.toDomain()
    }

    override suspend fun updateSettings(settings: AccountSettings): Result<AccountSettings> = runCatching {
        apiService.updateSettings(
            AccountSettingsDto(
                notificationMode = settings.notificationMode,
                readReceiptsEnabled = settings.readReceiptsEnabled,
                discoverableInFriends = settings.discoverableInFriends,
                discoverableInDating = settings.discoverableInDating,
                discoverableInCasual = settings.discoverableInCasual,
                accessibility = AccessibilityPrefsDto(
                    highContrast = settings.accessibility.highContrast,
                    largeText = settings.accessibility.largeText,
                    reduceMotion = settings.accessibility.reduceMotion,
                ),
            ),
        ).data.toDomain()
    }

    override suspend fun exportDsarData(): Result<String> = runCatching {
        val dto = apiService.exportDsarData().data
        "Exported for ${dto.userId} at ${dto.exportedAt}"
    }

    override suspend fun fetchRelationshipInsights(
        analyticsConsentGranted: Boolean,
        viewerSentCount: Int,
        otherSentCount: Int,
    ): Result<RelationshipInsightSummary> = runCatching {
        val dto = apiService.getRelationshipInsights(analyticsConsentGranted, viewerSentCount, otherSentCount).data
        RelationshipInsightSummary(
            deterministicOnly = dto.deterministicOnly,
            aiUsed = dto.aiUsed,
            privateBalanceHint = dto.privateBalanceHint,
            disclaimer = dto.disclaimer,
        )
    }

    private fun AccountSettingsDto.toDomain(): AccountSettings = AccountSettings(
        notificationMode = notificationMode,
        readReceiptsEnabled = readReceiptsEnabled,
        discoverableInFriends = discoverableInFriends,
        discoverableInDating = discoverableInDating,
        discoverableInCasual = discoverableInCasual,
        accessibility = AccessibilityPrefs(
            highContrast = accessibility.highContrast,
            largeText = accessibility.largeText,
            reduceMotion = accessibility.reduceMotion,
        ),
    )
}
