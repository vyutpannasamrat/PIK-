package com.pik.feature.support

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SupportStateMachineTest {
    @Test
    fun `contains all 15 required support categories`() {
        assertEquals(15, SupportCategory.entries.size)
        assertTrue(SupportCategory.HARASSMENT_ABUSE_REPORTS.isSafetyUrgent)
        assertTrue(SupportCategory.SECURITY_SUSPICIOUS_ACTIVITY.isSafetyUrgent)
    }

    @Test
    fun `enforces valid ticket transitions and 14-day reopen window`() {
        assertTrue(SupportStateMachine.canTransition(SupportTicketStatus.SUBMITTED, SupportTicketStatus.OPEN))
        assertFalse(SupportStateMachine.canTransition(SupportTicketStatus.SUBMITTED, SupportTicketStatus.CLOSED))

        val now = 20_000_000_000L
        assertTrue(SupportStateMachine.canCustomerReopen(SupportTicketStatus.RESOLVED, now - 1000L, now))
        assertFalse(
            SupportStateMachine.canCustomerReopen(
                SupportTicketStatus.RESOLVED,
                now - (15L * 24L * 60L * 60L * 1000L),
                now,
            ),
        )
    }
}
