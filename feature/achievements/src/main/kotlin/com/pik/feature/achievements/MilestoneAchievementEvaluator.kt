package com.pik.feature.achievements

enum class PikMilestone(val title: String) {
    FIRST_VERIFIED_CIRCLE("Verified 18+ Member"),
    FIRST_EVERYTHING_MEMORY("First Everything Recorded"),
    PROMISE_KEEPER("Promise Kept Without Streak Pressure"),
}

object MilestoneAchievementEvaluator {
    fun unlockedMilestones(
        isAgeVerified: Boolean,
        sharedMemoriesCount: Int,
        keptPromisesCount: Int,
    ): Set<PikMilestone> = buildSet {
        if (isAgeVerified) add(PikMilestone.FIRST_VERIFIED_CIRCLE)
        if (sharedMemoriesCount > 0) add(PikMilestone.FIRST_EVERYTHING_MEMORY)
        if (keptPromisesCount > 0) add(PikMilestone.PROMISE_KEEPER)
    }
}
