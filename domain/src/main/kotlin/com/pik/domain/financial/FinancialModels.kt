package com.pik.domain.financial

import java.math.BigDecimal

/**
 * Exact decimal money representation (never Float/Double — AGENTS.md Section 4).
 */
data class ExpenseShare(
    val participantId: String,
    val shareAmount: BigDecimal,
    val isSettled: Boolean,
)

data class ExpenseRecord(
    val id: String,
    val connectionId: String,
    val payerId: String,
    val totalAmount: BigDecimal,
    val currencyCode: String = "INR",
    val category: String,
    val mutualAgreementConfirmed: Boolean,
    val shares: List<ExpenseShare>,
)

/**
 * Gifts are stored separately and NEVER automatically counted as debt (AGENTS.md Section 6).
 */
data class GiftRecord(
    val id: String,
    val connectionId: String,
    val giverId: String,
    val receiverId: String,
    val title: String,
    val estimatedAmount: BigDecimal?,
    val occasion: String?,
)

enum class BreakupSettlementStatus {
    PENDING_MUTUAL_REVIEW,
    AGREED,
    SETTLED,
    CLOSED_NO_DEBT,
}

data class BreakupSettlementSummary(
    val connectionId: String,
    val netAgreedBalance: BigDecimal,
    val status: BreakupSettlementStatus,
    val newSharedRecordsFrozen: Boolean = true,
)
