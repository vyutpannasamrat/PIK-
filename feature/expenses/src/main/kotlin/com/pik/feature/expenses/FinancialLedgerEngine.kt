package com.pik.feature.expenses

import com.pik.domain.financial.BreakupSettlementStatus
import com.pik.domain.financial.BreakupSettlementSummary
import com.pik.domain.financial.ExpenseRecord
import com.pik.domain.financial.GiftRecord
import java.math.BigDecimal
import java.math.RoundingMode

/**
 * DUO WALLET exact-decimal ledger engine (F-12 / PIK-FIN-001 / PIK-FIN-002 / AGENTS.md Section 6).
 * - Never uses Float/Double.
 * - Gifts are NEVER automatically counted as debt.
 * - Breakup settlement only includes mutually agreed, unsettled expenses.
 */
object FinancialLedgerEngine {

    fun splitEqually(totalAmount: BigDecimal, participantCount: Int): List<BigDecimal> {
        require(totalAmount > BigDecimal.ZERO) { "Total must be positive" }
        require(participantCount > 0) { "At least one participant required" }

        val count = BigDecimal.valueOf(participantCount.toLong())
        val baseShare = totalAmount.divide(count, 2, RoundingMode.DOWN)
        val remainder = totalAmount.subtract(baseShare.multiply(count))
        val shares = MutableList(participantCount) { baseShare }
        if (remainder > BigDecimal.ZERO) {
            shares[0] = shares[0].add(remainder)
        }
        return shares
    }

    fun computeBreakupSettlement(
        connectionId: String,
        viewerId: String,
        expenses: List<ExpenseRecord>,
        @Suppress("UNUSED_PARAMETER") gifts: List<GiftRecord>, // Explicitly excluded from debt
    ): BreakupSettlementSummary {
        var netOwedToViewer = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP)

        expenses
            .filter { it.connectionId == connectionId && it.mutualAgreementConfirmed }
            .forEach { expense ->
                expense.shares.filter { !it.isSettled }.forEach { share ->
                    if (expense.payerId == viewerId && share.participantId != viewerId) {
                        netOwedToViewer = netOwedToViewer.add(share.shareAmount)
                    } else if (expense.payerId != viewerId && share.participantId == viewerId) {
                        netOwedToViewer = netOwedToViewer.subtract(share.shareAmount)
                    }
                }
            }

        val status = if (netOwedToViewer.compareTo(BigDecimal.ZERO) == 0) {
            BreakupSettlementStatus.CLOSED_NO_DEBT
        } else {
            BreakupSettlementStatus.PENDING_MUTUAL_REVIEW
        }
        return BreakupSettlementSummary(
            connectionId = connectionId,
            netAgreedBalance = netOwedToViewer,
            status = status,
            newSharedRecordsFrozen = true,
        )
    }
}
