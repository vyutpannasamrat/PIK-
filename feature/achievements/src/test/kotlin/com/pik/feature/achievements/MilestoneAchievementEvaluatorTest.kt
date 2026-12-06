package com.pik.feature.achievements

import org.junit.Assert.assertEquals
import org.junit.Test

class MilestoneAchievementEvaluatorTest {
    @Test
    fun `evaluates milestones without dark-pattern streak penalties`() {
        val unlocked = MilestoneAchievementEvaluator.unlockedMilestones(
            isAgeVerified = true,
            sharedMemoriesCount = 1,
            keptPromisesCount = 2,
        )
        assertEquals(PikMilestone.entries.toSet(), unlocked)
    }
}
