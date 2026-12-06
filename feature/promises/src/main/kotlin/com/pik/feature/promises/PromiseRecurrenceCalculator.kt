package com.pik.feature.promises

import com.pik.domain.commitments.RecurrenceRule
import java.time.Instant
import java.time.ZoneId
import java.time.ZonedDateTime

/**
 * Timezone-preserving recurrence calculator for Promise Garden & Reminders (F-15 / PIK-CAL-001).
 */
object PromiseRecurrenceCalculator {
    fun nextDueUtcMs(
        currentDueUtcMs: Long,
        rule: RecurrenceRule,
        userTimezone: String,
        customIntervalDays: Long = 7L,
    ): Long? {
        if (rule == RecurrenceRule.NONE) return null
        val zone = runCatching { ZoneId.of(userTimezone) }.getOrDefault(ZoneId.of("Asia/Kolkata"))
        val local = ZonedDateTime.ofInstant(Instant.ofEpochMilli(currentDueUtcMs), zone)
        val daysToAdd = when (rule) {
            RecurrenceRule.WEEKLY -> 7L
            RecurrenceRule.EVERY_4_DAYS -> 4L
            RecurrenceRule.CUSTOM -> customIntervalDays.coerceAtLeast(1L)
            RecurrenceRule.NONE -> 0L
        }
        return local.plusDays(daysToAdd).toInstant().toEpochMilli()
    }
}
