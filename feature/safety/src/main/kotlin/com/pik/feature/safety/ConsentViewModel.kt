package com.pik.feature.safety

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pik.domain.auth.AuthRepository
import com.pik.domain.safety.ConsentPreference
import com.pik.domain.safety.ConsentScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ConsentViewModel @Inject constructor(
    private val authRepository: AuthRepository,
) : ViewModel() {

    private val stateHolder = SafetyConsentStateHolder()
    val consents: StateFlow<Map<ConsentScope, ConsentPreference>> = stateHolder.consents

    private val _consentNotice = MutableStateFlow<String?>(null)
    val consentNotice: StateFlow<String?> = _consentNotice.asStateFlow()

    fun setConsent(scope: ConsentScope, granted: Boolean) {
        stateHolder.setConsent(scope, granted)
        viewModelScope.launch {
            authRepository.recordConsent(
                consentType = scope.name,
                granted = granted,
                policyVersion = "2026-12-01",
            ).onSuccess {
                _consentNotice.value = "${scope.name} consent ${if (granted) "granted" else "withdrawn"} and persisted"
            }.onFailure {
                _consentNotice.value = "${scope.name} updated locally; backend sync failed"
            }
        }
    }
}
