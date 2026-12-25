package com.pik.feature.support

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pik.core.designsystem.PikUiState
import com.pik.domain.support.SupportRepository
import com.pik.domain.support.SupportTicketItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SupportUiData(
    val tickets: List<SupportTicketItem> = emptyList(),
    val statusMessage: String? = null,
)

@HiltViewModel
class SupportViewModel @Inject constructor(
    private val supportRepository: SupportRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<PikUiState<SupportUiData>>(PikUiState.Success(SupportUiData()))
    val uiState: StateFlow<PikUiState<SupportUiData>> = _uiState.asStateFlow()

    private fun current(): SupportUiData =
        (_uiState.value as? PikUiState.Success)?.data ?: SupportUiData()

    fun loadTickets() {
        viewModelScope.launch {
            supportRepository.listTickets()
                .onSuccess { list ->
                    _uiState.value = PikUiState.Success(current().copy(tickets = list, statusMessage = null))
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Error(err.message ?: "Unable to load support tickets. Please retry.")
                }
        }
    }

    fun submitTicket(category: SupportCategory, subject: String, description: String) {
        if (subject.isBlank() || description.isBlank()) {
            _uiState.value = PikUiState.Success(
                current().copy(statusMessage = "Subject and description are required."),
            )
            return
        }
        val prev = current()
        viewModelScope.launch {
            supportRepository.createTicket(
                categorySlug = category.name.lowercase(),
                subject = subject.trim(),
                description = description.trim(),
            ).onSuccess { created ->
                _uiState.value = PikUiState.Success(
                    prev.copy(
                        tickets = listOf(created) + prev.tickets,
                        statusMessage = "Ticket ${created.ticketNumber} submitted to human support",
                    ),
                )
            }.onFailure { err ->
                _uiState.value = PikUiState.Success(
                    prev.copy(statusMessage = err.message ?: "Failed to submit support ticket. Please retry."),
                )
            }
        }
    }
}
