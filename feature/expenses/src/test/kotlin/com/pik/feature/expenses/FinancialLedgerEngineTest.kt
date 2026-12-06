package com.pik.feature.expenses

import com.pik.domain.financial.BreakupSettlementStatus
import com.pik.domain.financial.ExpenseRecord
import com.pik.domain.financial.ExpenseShare
import com.pik.domain.financial.GiftRecord
import org.junit.Assert.assertEquals
import org.junit.Test
import java.math.BigDecimal

class FinancialLedgerEngineTest {
    @Test
    fun `gifts never count as debt and unconfirmed expenses are excluded from breakup settlement`() {
        val shares = FinancialLedgerEngine.splitEqually(BigDecimal("100.01"), 2)
        assertEquals(listOf(BigDecimal("50.01"), BigDecimal("50.00")), shares)

        val agreedExpense = ExpenseRecord(
            id = "e1",
            connectionId = "c1",
            payerId = "u1",
            totalAmount = BigDecimal("100.00"),
            category = "Food",
            mutualAgreementConfirmed = true,
            shares = listOf(ExpenseShare("u2", BigDecimal("50.00"), isSettled = false)),
        )
        val unconfirmedExpense = agreedExpense.copy(id = "e2", mutualAgreementConfirmed = false)
        val gift = GiftRecord("g1", "c1", "u1", "u2", "Watch", BigDecimal("5000.00"), "Birthday")

        val summary = FinancialLedgerEngine.computeBreakupSettlement(
            connectionId = "c1",
            viewerId = "u1",
            expenses = listOf(agreedExpense, unconfirmedExpense),
            gifts = listOf(gift),
        )
        assertEquals(BigDecimal("50.00"), summary.netAgreedBalance)
        assertEquals(BreakupSettlementStatus.PENDING_MUTUAL_REVIEW, summary.status)
    }
}
