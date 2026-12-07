package com.pik.feature.expenses

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.pik.core.designsystem.PikPrimaryButton
import com.pik.core.designsystem.PikStateContainer
import com.pik.core.designsystem.PikSurfaceCard
import com.pik.core.designsystem.PikTextField
import com.pik.domain.financial.ExpenseShare
import java.math.BigDecimal

@Composable
fun DuoWalletScreen(
    connectionId: String = "conn-1",
    viewModel: DuoWalletViewModel = hiltViewModel(),
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var titleInput by remember { mutableStateOf("") }
    var amountInput by remember { mutableStateOf("") }
    var partnerInput by remember { mutableStateOf("partner") }

    LaunchedEffect(connectionId) {
        viewModel.loadExpenses(connectionId)
    }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("DUO WALLET", style = MaterialTheme.typography.headlineSmall)
        PikStateContainer(
            state = uiState,
            onRetry = { viewModel.loadExpenses(connectionId) },
        ) { data ->
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                item {
                    PikSurfaceCard {
                        Text(
                            "Mutually Agreed Net Balance: ₹${data.netAgreedBalance.toPlainString()}",
                            style = MaterialTheme.typography.titleMedium,
                        )
                        Text(
                            "Gifts are recorded separately and never counted as debt.",
                            style = MaterialTheme.typography.bodySmall,
                        )
                        data.statusMessage?.let { msg ->
                            Text(msg, style = MaterialTheme.typography.labelMedium)
                        }
                        OutlinedButton(
                            onClick = { viewModel.confirmSettlement(connectionId) },
                            modifier = Modifier.padding(top = 8.dp),
                        ) {
                            Text("Confirm Mutual Settlement")
                        }
                    }
                }
                item {
                    PikSurfaceCard {
                        Text("Record Shared Expense", style = MaterialTheme.typography.titleMedium)
                        PikTextField(value = titleInput, onValueChange = { titleInput = it }, label = "Category / Title")
                        PikTextField(value = amountInput, onValueChange = { amountInput = it }, label = "Amount (INR)")
                        PikTextField(value = partnerInput, onValueChange = { partnerInput = it }, label = "Partner User ID")
                        PikPrimaryButton(
                            text = "Add Split Expense",
                            onClick = {
                                val parsed = amountInput.trim().toBigDecimalOrNull()
                                if (titleInput.isNotBlank() && parsed != null && parsed > BigDecimal.ZERO && partnerInput.isNotBlank()) {
                                    val shares = FinancialLedgerEngine.splitEqually(parsed, 2)
                                    viewModel.addSharedExpense(
                                        connectionId = connectionId,
                                        title = titleInput.trim(),
                                        totalAmount = parsed,
                                        shares = listOf(
                                            ExpenseShare("me", shares[0], true),
                                            ExpenseShare(partnerInput.trim(), shares[1], false),
                                        ),
                                    )
                                    titleInput = ""
                                    amountInput = ""
                                }
                            },
                            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                        )
                    }
                }
                items(data.expenses, key = { it.id }) { expense ->
                    PikSurfaceCard {
                        Text("${expense.category} · ₹${expense.totalAmount.toPlainString()}", style = MaterialTheme.typography.titleSmall)
                        Text(
                            "Mutual confirmation: ${expense.mutualAgreementConfirmed}",
                            style = MaterialTheme.typography.bodySmall,
                        )
                    }
                }
            }
        }
    }
}
