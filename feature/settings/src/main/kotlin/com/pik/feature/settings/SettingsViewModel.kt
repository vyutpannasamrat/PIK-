package com.pik.feature.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pik.core.designsystem.PikUiState
import com.pik.domain.settings.AccountSettings
import com.pik.domain.settings.SettingsAndAnalyticsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SettingsUiData(
    val settings: AccountSettings = AccountSettings(),
    val exportStatus: String? = null,
    val statusMessage: String? = null,
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val repository: SettingsAndAnalyticsRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<PikUiState<SettingsUiData>>(PikUiState.Success(SettingsUiData()))
    val uiState: StateFlow<PikUiState<SettingsUiData>> = _uiState.asStateFlow()

    private fun current(): SettingsUiData =
        (_uiState.value as? PikUiState.Success)?.data ?: SettingsUiData()

    fun loadSettings() {
        viewModelScope.launch {
            repository.getSettings()
                .onSuccess { settings ->
                    _uiState.value = PikUiState.Success(current().copy(settings = settings, statusMessage = null))
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Error(err.message ?: "Unable to load settings. Please retry.")
                }
        }
    }

    fun updateSettings(updated: AccountSettings) {
        val prev = current()
        viewModelScope.launch {
            repository.updateSettings(updated)
                .onSuccess { saved ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(settings = saved, statusMessage = "Settings saved"),
                    )
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(statusMessage = err.message ?: "Failed to save settings. Please retry."),
                    )
                }
        }
    }

    fun exportData() {
        val prev = current()
        viewModelScope.launch {
            repository.exportDsarData()
                .onSuccess { msg ->
                    _uiState.value = PikUiState.Success(prev.copy(exportStatus = msg, statusMessage = null))
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(statusMessage = err.message ?: "Data export failed. Please retry."),
                    )
                }
        }
    }
}
