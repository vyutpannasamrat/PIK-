package com.pik.domain.growth

data class PersistentPromiseItem(
    val id: String,
    val title: String,
    val recurrenceRule: String,
    val userTimezone: String,
    val status: String,
    val completed: Boolean,
    val createdAt: String,
)

data class SelfCareHabitItem(
    val id: String,
    val title: String,
    val completedCount: Int,
    val nonPunitiveNotice: String,
    val createdAt: String,
)

data class AchievementBadgeItem(
    val code: String,
    val title: String,
    val earnedAt: String,
)

data class SelfCareBundle(
    val habits: List<SelfCareHabitItem>,
    val achievements: List<AchievementBadgeItem>,
)

data class ConnectionRankResult(
    val connectionId: String,
    val currentRank: String,
    val status: String,
    val exclusiveConfirmed: Boolean,
    val externalDiscoveryPaused: Boolean,
)

interface GrowthRepository {
    suspend fun listPromises(): Result<List<PersistentPromiseItem>>
    suspend fun createPromise(
        title: String,
        recurrenceRule: String = "NONE",
        userTimezone: String = "Asia/Kolkata",
    ): Result<PersistentPromiseItem>
    suspend fun respondPromise(promiseId: String, action: String): Result<PersistentPromiseItem>
    suspend fun listSelfCareAndAchievements(): Result<SelfCareBundle>
    suspend fun logSelfCareHabit(title: String): Result<SelfCareBundle>
    suspend fun transitionConnectionRank(
        connectionId: String,
        userA: String,
        userB: String,
        currentRank: String,
        targetRank: String,
        bothConfirmed: Boolean,
        confirmExclusive: Boolean,
    ): Result<ConnectionRankResult>
}
