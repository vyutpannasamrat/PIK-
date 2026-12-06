package com.pik.feature.expenses

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.pik.domain.financial.ExpenseRecord
import com.pik.domain.financial.ExpenseShare
import com.pik.domain.financial.GiftRecord
import java.math.BigDecimal

@Composable
fun DuoWalletScreen(modifier: Modifier = Modifier) {
    val summary = remember {
        val shares = FinancialLedgerEngine.splitEqually(BigDecimal("650.00"), 2)
        val expense = ExpenseRecord(
            id = "e1",
            connectionId = "conn-1",
            payerId = "me",
            totalAmount = BigDecimal("650.00"),
            category = "Cafe",
            mutualAgreementConfirmed = true,
            shares = listOf(
                ExpenseShare("me", shares[0], true),
                ExpenseShare("partner", shares[1], false),
            ),
        )
        val gift = GiftRecord("g1", "conn-1", "me", "partner", "Flowers", BigDecimal("400.00"), "Surprise")
        FinancialLedgerEngine.computeBreakupSettlement("conn-1", "me", listOf(expense), listOf(gift))
    }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("DUO WALLET", style = MaterialTheme.typography.headlineSmall)
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Mutually Agreed Net Balance: ₹${summary.netAgreedBalance}", style = MaterialTheme.typography.titleMedium)
                Text("Gifts are recorded separately and never counted as debt.", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
