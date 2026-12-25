package com.pik.feature.expenses

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pik.core.database.UserSessionDao
import com.pik.core.designsystem.PikUiState
import com.pik.domain.financial.DuoExpenseRepository
import com.pik.domain.financial.ExpenseRecord
import com.pik.domain.financial.ExpenseShare
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.math.BigDecimal
import java.util.UUID
import javax.inject.Inject

data class DuoWalletUiData(
    val netAgreedBalance: BigDecimal = BigDecimal.ZERO,
    val expenses: List<ExpenseRecord> = emptyList(),
    val statusMessage: String? = null,
)

@HiltViewModel
class DuoWalletViewModel @Inject constructor(
    private val expenseRepository: DuoExpenseRepository,
    private val userSessionDao: UserSessionDao,
) : ViewModel() {

    private val _uiState = MutableStateFlow<PikUiState<DuoWalletUiData>>(PikUiState.Success(DuoWalletUiData()))
    val uiState: StateFlow<PikUiState<DuoWalletUiData>> = _uiState.asStateFlow()

    private fun current(): DuoWalletUiData =
        (_uiState.value as? PikUiState.Success)?.data ?: DuoWalletUiData()

    fun loadExpenses(connectionId: String) {
        viewModelScope.launch {
            expenseRepository.listExpenses(connectionId)
                .onSuccess { (net, list) ->
                    _uiState.value = PikUiState.Success(
                        current().copy(netAgreedBalance = net, expenses = list, statusMessage = null),
                    )
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Error(err.message ?: "Unable to load expenses. Please retry.")
                }
        }
    }

    fun addSharedExpense(
        connectionId: String,
        title: String,
        totalAmount: BigDecimal,
        shares: List<ExpenseShare>,
    ) {
        if (title.isBlank() || totalAmount <= BigDecimal.ZERO) {
            _uiState.value = PikUiState.Success(
                current().copy(statusMessage = "Enter a valid title and positive amount."),
            )
            return
        }
        val prev = current()
        viewModelScope.launch {
            expenseRepository.createExpense(
                connectionId = connectionId,
                title = title.trim(),
                totalAmount = totalAmount,
                shares = shares,
                idempotencyKey = UUID.randomUUID().toString(),
            ).onSuccess { created ->
                _uiState.value = PikUiState.Success(
                    prev.copy(expenses = prev.expenses + created, statusMessage = "Expense recorded"),
                )
            }.onFailure { err ->
                _uiState.value = PikUiState.Success(
                    prev.copy(statusMessage = err.message ?: "Failed to record shared expense."),
                )
            }
        }
    }

    fun addSplitExpenseForSignedInUser(
        connectionId: String,
        title: String,
        totalAmount: BigDecimal,
        partnerUserId: String,
    ) {
        if (connectionId.isBlank() || title.isBlank() || partnerUserId.isBlank() || totalAmount <= BigDecimal.ZERO) {
            _uiState.value = PikUiState.Success(
                current().copy(statusMessage = "Connection ID, title, partner ID, and positive amount are required."),
            )
            return
        }
        val prev = current()
        viewModelScope.launch {
            val selfUserId = userSessionDao.getLatest()?.userId?.takeIf { it.isNotBlank() }
            if (selfUserId == null) {
                _uiState.value = PikUiState.Success(
                    prev.copy(statusMessage = "Please sign in before recording a shared expense."),
                )
                return@launch
            }
            val split = FinancialLedgerEngine.splitEqually(totalAmount, 2)
            val shares = listOf(
                ExpenseShare(selfUserId, split[0], true),
                ExpenseShare(partnerUserId.trim(), split[1], false),
            )
            expenseRepository.createExpense(
                connectionId = connectionId.trim(),
                title = title.trim(),
                totalAmount = totalAmount,
                shares = shares,
                idempotencyKey = UUID.randomUUID().toString(),
            ).onSuccess { created ->
                _uiState.value = PikUiState.Success(
                    prev.copy(expenses = prev.expenses + created, statusMessage = "Expense recorded"),
                )
            }.onFailure { err ->
                _uiState.value = PikUiState.Success(
                    prev.copy(statusMessage = err.message ?: "Failed to record shared expense."),
                )
            }
        }
    }

    fun confirmSettlement(connectionId: String) {
        val prev = current()
        viewModelScope.launch {
            expenseRepository.confirmSettlement(connectionId)
                .onSuccess { settledNet ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(
                            netAgreedBalance = BigDecimal.ZERO,
                            statusMessage = "Settled ₹${settledNet.toPlainString()} (non-custodial record)",
                        ),
                    )
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(statusMessage = err.message ?: "Unable to confirm settlement."),
                    )
                }
        }
    }
}
