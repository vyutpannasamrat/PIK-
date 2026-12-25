package com.pik.feature.safety

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pik.core.designsystem.PikUiState
import com.pik.domain.safety.ModerationCase
import com.pik.domain.safety.ReportCategory
import com.pik.domain.safety.SafetyReportRequest
import com.pik.domain.safety.SafetyRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SafetyCentreUiData(
    val blockedUserIds: List<String> = emptyList(),
    val lastCreatedCase: ModerationCase? = null,
    val statusMessage: String? = null,
)

@HiltViewModel
class SafetyViewModel @Inject constructor(
    private val safetyRepository: SafetyRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<PikUiState<SafetyCentreUiData>>(
        PikUiState.Success(SafetyCentreUiData()),
    )
    val uiState: StateFlow<PikUiState<SafetyCentreUiData>> = _uiState.asStateFlow()

    private fun current(): SafetyCentreUiData =
        (_uiState.value as? PikUiState.Success)?.data ?: SafetyCentreUiData()

    fun refreshBlocks() {
        viewModelScope.launch {
            safetyRepository.listBlockedUsers()
                .onSuccess { ids ->
                    _uiState.value = PikUiState.Success(current().copy(blockedUserIds = ids, statusMessage = null))
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Error(err.message ?: "Unable to load blocked users. Please retry.")
                }
        }
    }

    fun blockUser(targetUserId: String) {
        if (targetUserId.isBlank()) return
        val prev = current()
        viewModelScope.launch {
            safetyRepository.blockUser(targetUserId.trim())
                .onSuccess { ids ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(blockedUserIds = ids, statusMessage = "Blocked ${targetUserId.trim()}"),
                    )
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(statusMessage = err.message ?: "Failed to block user. Please retry."),
                    )
                }
        }
    }

    fun unblockUser(targetUserId: String) {
        val prev = current()
        viewModelScope.launch {
            safetyRepository.unblockUser(targetUserId.trim())
                .onSuccess { ids ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(blockedUserIds = ids, statusMessage = "Unblocked ${targetUserId.trim()}"),
                    )
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(statusMessage = err.message ?: "Failed to unblock user. Please retry."),
                    )
                }
        }
    }

    fun submitReport(targetUserId: String, category: ReportCategory, notes: String) {
        if (targetUserId.isBlank()) {
            _uiState.value = PikUiState.Success(current().copy(statusMessage = "Target user ID is required."))
            return
        }
        val prev = current()
        viewModelScope.launch {
            safetyRepository.submitReport(
                SafetyReportRequest(
                    targetUserId = targetUserId.trim(),
                    targetMessageId = null,
                    category = category,
                    notes = notes.trim(),
                ),
            ).onSuccess { modCase ->
                _uiState.value = PikUiState.Success(
                    prev.copy(lastCreatedCase = modCase, statusMessage = "Report submitted (${modCase.status})"),
                )
            }.onFailure { err ->
                _uiState.value = PikUiState.Success(
                    prev.copy(statusMessage = err.message ?: "Unable to submit safety report. Please retry."),
                )
            }
        }
    }
}
