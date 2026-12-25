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
import java.math.BigDecimal

@Composable
fun DuoWalletScreen(
    connectionId: String = "",
    viewModel: DuoWalletViewModel = hiltViewModel(),
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var connectionIdInput by remember(connectionId) { mutableStateOf(connectionId) }
    var titleInput by remember { mutableStateOf("") }
    var amountInput by remember { mutableStateOf("") }
    var partnerInput by remember { mutableStateOf("") }

    LaunchedEffect(connectionId) {
        if (connectionId.isNotBlank()) {
            viewModel.loadExpenses(connectionId)
        }
    }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("DUO WALLET", style = MaterialTheme.typography.headlineSmall)
        PikStateContainer(
            state = uiState,
            onRetry = {
                if (connectionIdInput.isNotBlank()) viewModel.loadExpenses(connectionIdInput.trim())
            },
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
                            enabled = connectionIdInput.isNotBlank(),
                            onClick = { viewModel.confirmSettlement(connectionIdInput.trim()) },
                            modifier = Modifier.padding(top = 8.dp),
                        ) {
                            Text("Confirm Mutual Settlement")
                        }
                    }
                }
                item {
                    PikSurfaceCard {
                        Text("Record Shared Expense", style = MaterialTheme.typography.titleMedium)
                        PikTextField(value = connectionIdInput, onValueChange = { connectionIdInput = it }, label = "Connection ID")
                        OutlinedButton(
                            enabled = connectionIdInput.isNotBlank(),
                            onClick = { viewModel.loadExpenses(connectionIdInput.trim()) },
                            modifier = Modifier.padding(vertical = 4.dp),
                        ) {
                            Text("Load Expenses")
                        }
                        PikTextField(value = titleInput, onValueChange = { titleInput = it }, label = "Category / Title")
                        PikTextField(value = amountInput, onValueChange = { amountInput = it }, label = "Amount (INR)")
                        PikTextField(value = partnerInput, onValueChange = { partnerInput = it }, label = "Partner User ID")
                        PikPrimaryButton(
                            text = "Add Split Expense",
                            onClick = {
                                val parsed = amountInput.trim().toBigDecimalOrNull()
                                if (parsed != null && parsed > BigDecimal.ZERO) {
                                    viewModel.addSplitExpenseForSignedInUser(
                                        connectionId = connectionIdInput,
                                        title = titleInput,
                                        totalAmount = parsed,
                                        partnerUserId = partnerInput,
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
