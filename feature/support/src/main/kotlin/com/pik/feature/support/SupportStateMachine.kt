package com.pik.feature.support

/**
 * Customer Support ticket transition rules (F-28 / ADR-039).
 * 100% human-operated; never permits AI auto-responses.
 */
object SupportStateMachine {
    private val validTransitions: Map<SupportTicketStatus, Set<SupportTicketStatus>> = mapOf(
        SupportTicketStatus.SUBMITTED to setOf(SupportTicketStatus.OPEN, SupportTicketStatus.ESCALATED),
        SupportTicketStatus.OPEN to setOf(SupportTicketStatus.ASSIGNED, SupportTicketStatus.IN_PROGRESS, SupportTicketStatus.ESCALATED),
        SupportTicketStatus.ASSIGNED to setOf(SupportTicketStatus.IN_PROGRESS, SupportTicketStatus.WAITING_FOR_USER, SupportTicketStatus.ESCALATED),
        SupportTicketStatus.IN_PROGRESS to setOf(SupportTicketStatus.WAITING_FOR_USER, SupportTicketStatus.RESOLVED, SupportTicketStatus.ESCALATED),
        SupportTicketStatus.WAITING_FOR_USER to setOf(SupportTicketStatus.IN_PROGRESS, SupportTicketStatus.RESOLVED, SupportTicketStatus.ESCALATED),
        SupportTicketStatus.RESOLVED to setOf(SupportTicketStatus.CLOSED, SupportTicketStatus.REOPENED),
        SupportTicketStatus.REOPENED to setOf(SupportTicketStatus.ASSIGNED, SupportTicketStatus.IN_PROGRESS, SupportTicketStatus.ESCALATED),
        SupportTicketStatus.ESCALATED to setOf(SupportTicketStatus.ASSIGNED, SupportTicketStatus.IN_PROGRESS, SupportTicketStatus.RESOLVED),
        SupportTicketStatus.CLOSED to emptySet(),
    )

    fun canTransition(from: SupportTicketStatus, to: SupportTicketStatus): Boolean {
        return validTransitions[from]?.contains(to) == true
    }

    fun canCustomerReopen(status: SupportTicketStatus, resolvedAtEpochMs: Long?, nowEpochMs: Long): Boolean {
        if (status != SupportTicketStatus.RESOLVED) return false
        val resolvedAt = resolvedAtEpochMs ?: return false
        return (nowEpochMs - resolvedAt) <= REOPEN_WINDOW_MS
    }

    private const val REOPEN_WINDOW_MS = 14L * 24L * 60L * 60L * 1000L
}
