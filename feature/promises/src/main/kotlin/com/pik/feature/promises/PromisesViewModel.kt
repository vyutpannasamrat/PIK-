package com.pik.feature.promises

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pik.core.designsystem.PikUiState
import com.pik.domain.growth.GrowthRepository
import com.pik.domain.growth.PersistentPromiseItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class PromisesUiData(
    val promises: List<PersistentPromiseItem> = emptyList(),
    val statusMessage: String? = null,
)

@HiltViewModel
class PromisesViewModel @Inject constructor(
    private val growthRepository: GrowthRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<PikUiState<PromisesUiData>>(PikUiState.Success(PromisesUiData()))
    val uiState: StateFlow<PikUiState<PromisesUiData>> = _uiState.asStateFlow()

    private fun current(): PromisesUiData =
        (_uiState.value as? PikUiState.Success)?.data ?: PromisesUiData()

    fun loadPromises() {
        viewModelScope.launch {
            growthRepository.listPromises()
                .onSuccess { list ->
                    _uiState.value = PikUiState.Success(current().copy(promises = list, statusMessage = null))
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Error(err.message ?: "Unable to load promises. Please retry.")
                }
        }
    }

    fun addPromise(title: String, recurrenceRule: String = "WEEKLY") {
        if (title.isBlank()) return
        val prev = current()
        viewModelScope.launch {
            growthRepository.createPromise(title = title.trim(), recurrenceRule = recurrenceRule)
                .onSuccess { created ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(
                            promises = listOf(created) + prev.promises,
                            statusMessage = "Promise saved (${created.userTimezone})",
                        ),
                    )
                }.onFailure { err ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(statusMessage = err.message ?: "Failed to save promise."),
                    )
                }
        }
    }

    fun completePromise(promiseId: String) {
        val prev = current()
        viewModelScope.launch {
            growthRepository.respondPromise(promiseId, "COMPLETE")
                .onSuccess { updated ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(
                            promises = prev.promises.map { if (it.id == updated.id) updated else it },
                            statusMessage = "Promise marked completed",
                        ),
                    )
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(statusMessage = err.message ?: "Failed to update promise."),
                    )
                }
        }
    }
}
