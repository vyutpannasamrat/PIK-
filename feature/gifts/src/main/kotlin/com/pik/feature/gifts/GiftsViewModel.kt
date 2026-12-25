package com.pik.feature.gifts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pik.core.designsystem.PikUiState
import com.pik.domain.financial.ExperienceRepository
import com.pik.domain.financial.GiftRecord
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class GiftsUiData(
    val occasion: String = "BIRTHDAY",
    val gifts: List<GiftRecord> = emptyList(),
    val suggestions: List<String> = emptyList(),
    val statusMessage: String? = null,
)

@HiltViewModel
class GiftsViewModel @Inject constructor(
    private val experienceRepository: ExperienceRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<PikUiState<GiftsUiData>>(PikUiState.Success(GiftsUiData()))
    val uiState: StateFlow<PikUiState<GiftsUiData>> = _uiState.asStateFlow()

    private fun current(): GiftsUiData =
        (_uiState.value as? PikUiState.Success)?.data ?: GiftsUiData()

    fun loadGifts(occasion: String = current().occasion) {
        viewModelScope.launch {
            experienceRepository.listGifts(occasion)
                .onSuccess { bundle ->
                    _uiState.value = PikUiState.Success(
                        current().copy(occasion = occasion, gifts = bundle.gifts, suggestions = bundle.suggestions),
                    )
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Error(err.message ?: "Unable to load gifts. Please retry.")
                }
        }
    }

    fun recordGift(recipientUserId: String, occasion: String, title: String) {
        if (recipientUserId.isBlank() || title.isBlank()) {
            _uiState.value = PikUiState.Success(
                current().copy(statusMessage = "Recipient and gift title are required."),
            )
            return
        }
        val prev = current()
        viewModelScope.launch {
            experienceRepository.recordGift(recipientUserId.trim(), occasion, title.trim())
                .onSuccess { gift ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(gifts = prev.gifts + gift, statusMessage = "Gift saved (separate from debt)"),
                    )
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(statusMessage = err.message ?: "Failed to save gift. Please retry."),
                    )
                }
        }
    }
}
