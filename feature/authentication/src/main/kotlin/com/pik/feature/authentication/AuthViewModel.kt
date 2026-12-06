package com.pik.feature.authentication

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pik.core.designsystem.PikUiState
import com.pik.domain.auth.AuthMethod
import com.pik.domain.auth.AuthRepository
import com.pik.domain.auth.AuthSession
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AuthScreenData(
    val selectedMethod: AuthMethod = AuthMethod.PHONE_OTP,
    val destinationInput: String = "",
    val otpSent: Boolean = false,
    val activeSession: AuthSession? = null,
)

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<PikUiState<AuthScreenData>>(
        PikUiState.Success(AuthScreenData()),
    )
    val uiState: StateFlow<PikUiState<AuthScreenData>> = _uiState.asStateFlow()

    fun selectMethod(method: AuthMethod) {
        val current = (_uiState.value as? PikUiState.Success)?.data ?: AuthScreenData()
        _uiState.value = PikUiState.Success(current.copy(selectedMethod = method, otpSent = false))
    }

    fun requestOtp(destination: String) {
        val trimmed = destination.trim()
        if (trimmed.length < 5) {
            _uiState.value = PikUiState.Error("Please enter a valid phone number or email.")
            return
        }
        val current = (_uiState.value as? PikUiState.Success)?.data ?: AuthScreenData()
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
}
