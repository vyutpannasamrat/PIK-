package com.pik.domain.commitments

enum class RecurrenceRule {
    NONE,
    WEEKLY,
    EVERY_4_DAYS,
    CUSTOM,
}

data class PromiseItem(
    val id: String,
    val title: String,
    val recurrenceRule: RecurrenceRule,
    val userTimezone: String = "Asia/Kolkata",
    val dueAtUtcMs: Long?,
    val completed: Boolean = false,
)

/**
 * Separates religious belief (optional/private) from cultural celebration preference (AGENTS.md Section 2).
 */
data class CelebrationExperience(
    val id: String,
    val title: String,
    val isOpenPublicEvent: Boolean,
    val isCommunityRestrictedRitual: Boolean,
    val localDateLabel: String,
    val isPredictedDate: Boolean,
)
