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
    val connectionId: String = "",
    val netAgreedBalance: BigDecimal,
    val currencyCode: String = "INR",
    val status: BreakupSettlementStatus,
    val newSharedRecordsFrozen: Boolean = true,
    val giftsExcludedFromDebt: Boolean = true,
)

data class ExperienceProposal(
    val id: String,
    val title: String,
    val category: String,
    val partnerUserId: String,
    val status: String,
)

data class GiftsBundle(
    val gifts: List<GiftRecord>,
    val suggestions: List<String>,
)

interface DuoExpenseRepository {
    suspend fun createExpense(
        connectionId: String,
        title: String,
        totalAmount: BigDecimal,
        shares: List<ExpenseShare>,
        idempotencyKey: String,
    ): Result<ExpenseRecord>

    suspend fun listExpenses(connectionId: String): Result<Pair<BigDecimal, List<ExpenseRecord>>>
    suspend fun confirmSettlement(connectionId: String): Result<BigDecimal>
}

interface ExperienceRepository {
    suspend fun listProposals(): Result<List<ExperienceProposal>> = Result.success(emptyList())
    suspend fun createProposal(title: String, category: String, partnerUserId: String): Result<ExperienceProposal>
    suspend fun respondProposal(proposalId: String, confirm: Boolean): Result<ExperienceProposal>
    suspend fun computeCelebrationOverlap(prefsA: List<String>, prefsB: List<String>): Result<Double> = Result.success(0.0)
    suspend fun recordGift(recipientUserId: String, occasion: String, title: String): Result<GiftRecord>
    suspend fun listGifts(occasion: String): Result<GiftsBundle>
}
