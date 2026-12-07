package com.pik.data.growth

import com.pik.core.network.ConnectionRankPayloadDto
import com.pik.core.network.ConnectionRankRequestDto
import com.pik.core.network.CreatePromiseRequestDto
import com.pik.core.network.LogHabitRequestDto
import com.pik.core.network.PikApiService
import com.pik.core.network.PromiseDto
import com.pik.core.network.RespondPromiseRequestDto
import com.pik.domain.growth.AchievementBadgeItem
import com.pik.domain.growth.ConnectionRankResult
import com.pik.domain.growth.GrowthRepository
import com.pik.domain.growth.PersistentPromiseItem
import com.pik.domain.growth.SelfCareBundle
import com.pik.domain.growth.SelfCareHabitItem
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DefaultGrowthRepository @Inject constructor(
    private val apiService: PikApiService,
) : GrowthRepository {

    override suspend fun listPromises(): Result<List<PersistentPromiseItem>> = runCatching {
        apiService.getPromises().data.promises.map { it.toDomain() }
    }

    override suspend fun createPromise(
        title: String,
        recurrenceRule: String,
        userTimezone: String,
    ): Result<PersistentPromiseItem> = runCatching {
        apiService.createPromise(
            CreatePromiseRequestDto(
                title = title,
                recurrenceRule = recurrenceRule,
                userTimezone = userTimezone,
            ),
        ).data.toDomain()
    }

    override suspend fun respondPromise(promiseId: String, action: String): Result<PersistentPromiseItem> = runCatching {
        apiService.respondPromise(RespondPromiseRequestDto(promiseId = promiseId, action = action)).data.toDomain()
    }

    override suspend fun listSelfCareAndAchievements(): Result<SelfCareBundle> = runCatching {
        val dto = apiService.getSelfCareAndAchievements().data
        SelfCareBundle(
            habits = dto.habits.map {
                SelfCareHabitItem(it.id, it.title, it.completedCount, it.nonPunitiveNotice, it.createdAt)
            },
            achievements = dto.achievements.map {
                AchievementBadgeItem(it.code, it.title, it.earnedAt)
            },
        )
    }

    override suspend fun logSelfCareHabit(title: String): Result<SelfCareBundle> = runCatching {
        apiService.logSelfCareHabit(LogHabitRequestDto(title = title)).data
        listSelfCareAndAchievements().getOrThrow()
    }

    override suspend fun transitionConnectionRank(
        connectionId: String,
        userA: String,
        userB: String,
        currentRank: String,
        targetRank: String,
        bothConfirmed: Boolean,
        confirmExclusive: Boolean,
    ): Result<ConnectionRankResult> = runCatching {
        val dto = apiService.transitionConnectionRank(
            ConnectionRankRequestDto(
                connection = ConnectionRankPayloadDto(
                    id = connectionId,
                    userA = userA,
                    userB = userB,
                    currentRank = currentRank,
                ),
                targetRank = targetRank,
                bothConfirmed = bothConfirmed,
                confirmExclusive = confirmExclusive,
            ),
        ).data
        ConnectionRankResult(
            connectionId = dto.id.ifBlank { connectionId },
            currentRank = dto.currentRank.ifBlank { currentRank },
            status = dto.status,
            exclusiveConfirmed = dto.exclusiveConfirmed,
            externalDiscoveryPaused = dto.externalDiscoveryPaused,
        )
    }

    private fun PromiseDto.toDomain(): PersistentPromiseItem = PersistentPromiseItem(
        id = id,
        title = title,
        recurrenceRule = recurrenceRule,
        userTimezone = userTimezone,
        status = status,
        completed = completed,
        createdAt = createdAt,
    )
}
