package com.pik.feature.verification

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pik.core.designsystem.PikUiState
import com.pik.domain.auth.AuthRepository
import com.pik.domain.auth.VerificationOutcome
import com.pik.domain.discovery.ConnectionMode
import com.pik.domain.eligibility.EligibilityRepository
import com.pik.domain.profile.VerificationState
import com.pik.domain.profile.VerificationStatus
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class VerificationUiData(
    val state: VerificationState = VerificationState(
        age18PlusStatus = VerificationStatus.UNVERIFIED,
        identityStatus = VerificationStatus.UNVERIFIED,
        photoStatus = VerificationStatus.UNVERIFIED,
    ),
    val providerConfigured: Boolean = false,
    val notice: String? = null,
    val datingEligibilityLabel: String? = null,
)

@HiltViewModel
class VerificationViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val eligibilityRepository: EligibilityRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<PikUiState<VerificationUiData>>(
        PikUiState.Success(VerificationUiData()),
    )
    val uiState: StateFlow<PikUiState<VerificationUiData>> = _uiState.asStateFlow()

    fun refreshStatus() {
        viewModelScope.launch {
            val eligibilityRes = eligibilityRepository
                .evaluateServerEligibility("DISCOVERY_DATING", ConnectionMode.DATING)
            val eligibilityNote = eligibilityRes
                .getOrNull()
                ?.let { d -> if (d.allowed) "ELIGIBLE" else "LOCKED (${d.reasonCode})" }
                ?: "UNAVAILABLE"
            authRepository.getVerificationStatus()
                .onSuccess { snap ->
                    _uiState.value = PikUiState.Success(
                        VerificationUiData(
                            state = VerificationState(
                                age18PlusStatus = mapOutcome(snap.verificationOutcome),
                                identityStatus = VerificationStatus.UNVERIFIED,
                                photoStatus = VerificationStatus.UNVERIFIED,
                            ),
                            providerConfigured = snap.providerConfigured,
                            notice = snap.notice ?: snap.failureReason,
                            datingEligibilityLabel = eligibilityNote,
                        ),
                    )
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Error(err.message ?: "Unable to refresh verification status.")
                }
        }
    }

    fun startAgeVerification() {
        viewModelScope.launch {
            authRepository.startAgeVerification().onSuccess { snap ->
                _uiState.value = PikUiState.Success(
                    VerificationUiData(
                        state = VerificationState(
                            age18PlusStatus = mapOutcome(snap.verificationOutcome),
                            identityStatus = VerificationStatus.UNVERIFIED,
                            photoStatus = VerificationStatus.UNVERIFIED,
                        ),
                        providerConfigured = snap.providerConfigured,
                        notice = snap.notice ?: snap.failureReason,
                    ),
                )
            }.onFailure { err ->
                _uiState.value = PikUiState.Error(err.message ?: "Age verification unavailable.")
            }
        }
    }

    private fun mapOutcome(outcome: VerificationOutcome): VerificationStatus = when (outcome) {
        VerificationOutcome.VERIFIED -> VerificationStatus.VERIFIED
        VerificationOutcome.PENDING -> VerificationStatus.PENDING
        VerificationOutcome.FAILED -> VerificationStatus.UNVERIFIED
    }
}
