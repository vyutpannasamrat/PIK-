package com.pik.feature.authentication

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pik.core.designsystem.PikUiState
import com.pik.domain.auth.AccountStatus
import com.pik.domain.auth.AuthMethod
import com.pik.domain.auth.AuthRepository
import com.pik.domain.auth.AuthSession
import com.pik.domain.auth.VerificationOutcome
import com.pik.domain.auth.VerificationSnapshot
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

enum class AuthFlowStep {
    WELCOME,
    REGISTER,
    LOGIN,
    RECOVERY,
    VERIFICATION,
    VERIFICATION_PENDING,
    VERIFICATION_FAILED,
    ACCOUNT_RESTRICTED,
    CONSENT,
}

data class AuthScreenData(
    val step: AuthFlowStep = AuthFlowStep.WELCOME,
    val selectedMethod: AuthMethod = AuthMethod.EMAIL_PASSWORD,
    val destinationInput: String = "",
    val otpSent: Boolean = false,
    val activeSession: AuthSession? = null,
    val verification: VerificationSnapshot? = null,
    val recoveryNotice: String? = null,
    val restrictionReason: String? = null,
    val readyForOnboarding: Boolean = false,
)

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<PikUiState<AuthScreenData>>(
        PikUiState.Success(AuthScreenData()),
    )
    val uiState: StateFlow<PikUiState<AuthScreenData>> = _uiState.asStateFlow()

    private fun currentData(): AuthScreenData =
        (_uiState.value as? PikUiState.Success)?.data ?: AuthScreenData()

    fun navigateTo(step: AuthFlowStep) {
        _uiState.value = PikUiState.Success(currentData().copy(step = step, recoveryNotice = null))
    }

    fun selectMethod(method: AuthMethod) {
        _uiState.value = PikUiState.Success(currentData().copy(selectedMethod = method, otpSent = false))
    }

    fun requestOtp(destination: String) {
        val trimmed = destination.trim()
        if (trimmed.length < 5) {
            _uiState.value = PikUiState.Error("Please enter a valid phone number or email.")
            return
        }
        val current = currentData()
        _uiState.value = PikUiState.Loading
        viewModelScope.launch {
            authRepository.requestOtp(trimmed, current.selectedMethod)
                .onSuccess {
                    _uiState.value = PikUiState.Success(
                        current.copy(destinationInput = trimmed, otpSent = true),
                    )
                }
                .onFailure {
                    // Non-enumerating error copy (TM-08)
                    _uiState.value = PikUiState.Error("Unable to start verification right now. Please retry.")
                }
        }
    }

    fun register(email: String, password: String, displayName: String, dateOfBirthIso: String) {
        if (!email.contains("@") || password.length < 8 || displayName.isBlank() || dateOfBirthIso.length != 10) {
            _uiState.value = PikUiState.Error("Enter valid email, name, password (8+ chars), and DOB (YYYY-MM-DD).")
            return
        }
        val prev = currentData()
        _uiState.value = PikUiState.Loading
        viewModelScope.launch {
            authRepository.register(email.trim(), password, displayName.trim(), dateOfBirthIso.trim())
                .onSuccess { session ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(
                            activeSession = session,
                            step = AuthFlowStep.VERIFICATION,
                        ),
                    )
                }
                .onFailure { err ->
                    if (err.message?.contains("UNDERAGE", ignoreCase = true) == true) {
                        _uiState.value = PikUiState.Success(
                            prev.copy(
                                step = AuthFlowStep.ACCOUNT_RESTRICTED,
                                restrictionReason = "Pik is strictly 18+. Underage accounts cannot be activated.",
                            ),
                        )
                    } else {
                        _uiState.value = PikUiState.Error("Unable to complete registration. Check your details.")
                    }
                }
        }
    }

    fun login(email: String, password: String) {
        if (!email.contains("@") || password.isEmpty()) {
            _uiState.value = PikUiState.Error("Enter your email and password.")
            return
        }
        val prev = currentData()
        _uiState.value = PikUiState.Loading
        viewModelScope.launch {
            authRepository.login(email.trim(), password)
                .onSuccess { session ->
                    val nextStep = when {
                        session.accountStatus == AccountStatus.RESTRICTED ||
                            session.accountStatus == AccountStatus.SUSPENDED ||
                            session.accountStatus == AccountStatus.UNDERAGE_REJECTED -> AuthFlowStep.ACCOUNT_RESTRICTED
                        session.verificationOutcome == VerificationOutcome.FAILED -> AuthFlowStep.VERIFICATION_FAILED
                        session.verificationOutcome == VerificationOutcome.PENDING && !session.ageEligible18Plus -> AuthFlowStep.VERIFICATION
                        else -> AuthFlowStep.CONSENT
                    }
                    _uiState.value = PikUiState.Success(prev.copy(activeSession = session, step = nextStep))
                }
                .onFailure {
                    _uiState.value = PikUiState.Error("Invalid credentials or account temporarily locked.")
                }
        }
    }

    fun requestRecovery(email: String) {
        if (!email.contains("@")) {
            _uiState.value = PikUiState.Error("Enter a valid email address.")
            return
        }
        val prev = currentData()
        _uiState.value = PikUiState.Loading
        viewModelScope.launch {
            authRepository.requestRecovery(email.trim())
                .onSuccess { notice ->
                    _uiState.value = PikUiState.Success(prev.copy(step = AuthFlowStep.RECOVERY, recoveryNotice = notice))
                }
                .onFailure {
                    _uiState.value = PikUiState.Error("Unable to submit recovery request right now.")
                }
        }
    }

    fun startAgeVerification() {
        val prev = currentData()
        _uiState.value = PikUiState.Loading
        viewModelScope.launch {
            authRepository.startAgeVerification()
                .onSuccess { snap ->
                    val nextStep = when (snap.verificationOutcome) {
                        VerificationOutcome.VERIFIED -> AuthFlowStep.CONSENT
                        VerificationOutcome.FAILED -> AuthFlowStep.VERIFICATION_FAILED
                        VerificationOutcome.PENDING -> AuthFlowStep.VERIFICATION_PENDING
                    }
                    _uiState.value = PikUiState.Success(prev.copy(verification = snap, step = nextStep))
                }
                .onFailure {
                    _uiState.value = PikUiState.Error("Unable to start age verification.")
                }
        }
    }

    fun refreshVerificationStatus() {
        val prev = currentData()
        _uiState.value = PikUiState.Loading
        viewModelScope.launch {
            authRepository.getVerificationStatus()
                .onSuccess { snap ->
                    val nextStep = when {
                        snap.accountStatus == AccountStatus.RESTRICTED ||
                            snap.accountStatus == AccountStatus.UNDERAGE_REJECTED -> AuthFlowStep.ACCOUNT_RESTRICTED
                        snap.verificationOutcome == VerificationOutcome.VERIFIED -> AuthFlowStep.CONSENT
                        snap.verificationOutcome == VerificationOutcome.FAILED -> AuthFlowStep.VERIFICATION_FAILED
                        else -> AuthFlowStep.VERIFICATION_PENDING
                    }
                    _uiState.value = PikUiState.Success(prev.copy(verification = snap, step = nextStep))
                }
                .onFailure {
                    _uiState.value = PikUiState.Error("Unable to check verification status.")
                }
        }
    }

    fun grantRequiredConsents(termsAccepted: Boolean, privacyAccepted: Boolean) {
        if (!termsAccepted || !privacyAccepted) {
            _uiState.value = PikUiState.Error("Terms of Service and Privacy Policy acceptance are required.")
            return
        }
        val prev = currentData()
        _uiState.value = PikUiState.Loading
        viewModelScope.launch {
            val terms = authRepository.recordConsent("TERMS_OF_SERVICE", true, "2026-12-01")
            val privacy = authRepository.recordConsent("PRIVACY_POLICY", true, "2026-12-01")
            if (terms.isSuccess && privacy.isSuccess) {
                _uiState.value = PikUiState.Success(prev.copy(readyForOnboarding = true))
            } else {
                _uiState.value = PikUiState.Error("Failed to record consent preferences.")
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            authRepository.logout()
            _uiState.value = PikUiState.Success(AuthScreenData(step = AuthFlowStep.WELCOME))
        }
    }

    fun initiateAccountDeletion() {
        val prev = currentData()
        viewModelScope.launch {
            authRepository.initiateAccountDeletion()
                .onSuccess { status ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(
                            activeSession = null,
                            step = AuthFlowStep.ACCOUNT_RESTRICTED,
                            restrictionReason = "Account status: ${status.name}. Active sessions revoked.",
                        ),
                    )
                }
                .onFailure {
                    _uiState.value = PikUiState.Error("Unable to initiate account deletion.")
                }
        }
    }
}
