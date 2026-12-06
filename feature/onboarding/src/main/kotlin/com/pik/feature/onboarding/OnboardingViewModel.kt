package com.pik.feature.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pik.core.designsystem.PikUiState
import com.pik.domain.auth.AuthRepository
import com.pik.domain.auth.OnboardingSubmission
import com.pik.domain.discovery.ConnectionMode
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class OnboardingUiData(
    val selectedModes: Set<ConnectionMode> = setOf(ConnectionMode.FRIENDS),
    val communicationStyle: String = "Direct & Kind",
    val weekendVibe: String = "Coffee & Walks",
    val profileBioDraft: String = "",
    val currentStep: Int = 1,
    val completedAt: String? = null,
)

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val authRepository: AuthRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<PikUiState<OnboardingUiData>>(
        PikUiState.Success(OnboardingUiData()),
    )
    val uiState: StateFlow<PikUiState<OnboardingUiData>> = _uiState.asStateFlow()

    private fun current(): OnboardingUiData =
        (_uiState.value as? PikUiState.Success)?.data ?: OnboardingUiData()

    fun toggleMode(mode: ConnectionMode) {
        val data = current()
        val updated = if (mode in data.selectedModes && data.selectedModes.size > 1) {
            data.selectedModes - mode
        } else {
            data.selectedModes + mode
        }
        _uiState.value = PikUiState.Success(data.copy(selectedModes = updated))
    }

    fun updateQuestionnaire(communicationStyle: String, weekendVibe: String, profileBioDraft: String) {
        _uiState.value = PikUiState.Success(
            current().copy(
                communicationStyle = communicationStyle,
                weekendVibe = weekendVibe,
                profileBioDraft = profileBioDraft,
            ),
        )
    }

    fun submitOnboarding() {
        val data = current()
        _uiState.value = PikUiState.Loading
        viewModelScope.launch {
            authRepository.submitOnboarding(
                OnboardingSubmission(
                    selectedModes = data.selectedModes.map { it.name }.toSet(),
                    questionnaireAnswers = mapOf(
                        "communicationStyle" to data.communicationStyle,
                        "weekendVibe" to data.weekendVibe,
                        "bioDraft" to data.profileBioDraft,
                    ),
                    profileSetupStep = 3,
                ),
            ).onSuccess { completedAt ->
                _uiState.value = PikUiState.Success(data.copy(currentStep = 3, completedAt = completedAt.ifBlank { "completed" }))
            }.onFailure {
                _uiState.value = PikUiState.Error("Unable to complete onboarding. Ensure consents are granted.")
            }
        }
    }
}
