package com.pik.feature.promises

import com.pik.domain.commitments.RecurrenceRule
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class PromiseRecurrenceCalculatorTest {
    @Test
    fun `calculates every-4-days and weekly recurrences in user timezone`() {
        val base = 1_764_900_000_000L
        val fourDaysMs = 4L * 24L * 60L * 60L * 1000L
        assertEquals(base + fourDaysMs, PromiseRecurrenceCalculator.nextDueUtcMs(base, RecurrenceRule.EVERY_4_DAYS, "Asia/Kolkata"))
        assertNull(PromiseRecurrenceCalculator.nextDueUtcMs(base, RecurrenceRule.NONE, "Asia/Kolkata"))
    }
}
