package com.pik.feature.selfcare

/**
 * Non-punitive habit tracker for Pik Grow / Solo Mode (F-15 / F-19).
 * Missing a day never triggers punitive streak resets or shaming copy.
 */
data class HabitProgress(
    val habitId: String,
    val completedDays: Int,
    val isPaused: Boolean,
)

object SoloModeHabitTracker {
    fun recordCompletion(current: HabitProgress): HabitProgress {
        if (current.isPaused) return current
        return current.copy(completedDays = current.completedDays + 1)
    }

    fun pauseHabit(current: HabitProgress): HabitProgress = current.copy(isPaused = true)
    fun resumeHabit(current: HabitProgress): HabitProgress = current.copy(isPaused = false)
}
