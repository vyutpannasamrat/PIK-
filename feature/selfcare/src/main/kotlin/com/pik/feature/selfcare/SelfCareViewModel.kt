package com.pik.feature.selfcare

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pik.core.designsystem.PikUiState
import com.pik.domain.growth.GrowthRepository
import com.pik.domain.growth.SelfCareHabitItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SelfCareUiData(
    val habits: List<SelfCareHabitItem> = emptyList(),
    val statusMessage: String? = null,
)

@HiltViewModel
class SelfCareViewModel @Inject constructor(
    private val growthRepository: GrowthRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<PikUiState<SelfCareUiData>>(PikUiState.Success(SelfCareUiData()))
    val uiState: StateFlow<PikUiState<SelfCareUiData>> = _uiState.asStateFlow()

    private fun current(): SelfCareUiData =
        (_uiState.value as? PikUiState.Success)?.data ?: SelfCareUiData()

    fun loadHabits() {
        viewModelScope.launch {
            growthRepository.listSelfCareAndAchievements()
                .onSuccess { bundle ->
                    _uiState.value = PikUiState.Success(current().copy(habits = bundle.habits, statusMessage = null))
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Error(err.message ?: "Unable to load habits. Please retry.")
                }
        }
    }

    fun logHabit(title: String) {
        if (title.isBlank()) return
        val prev = current()
        viewModelScope.launch {
            growthRepository.logSelfCareHabit(title.trim())
                .onSuccess { bundle ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(
                            habits = bundle.habits,
                            statusMessage = "Logged calm check-in without streak pressure",
                        ),
                    )
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(statusMessage = err.message ?: "Failed to log habit. Please retry."),
                    )
                }
        }
    }
}
