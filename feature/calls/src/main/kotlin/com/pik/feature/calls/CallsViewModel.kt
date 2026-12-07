package com.pik.feature.calls

import androidx.lifecycle.ViewModel
import com.pik.core.designsystem.PikUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

data class CallsUiData(
    val callState: CallState = CallState.IDLE,
    val videoEnabled: Boolean = false,
    val statusNotice: String = "Ready. Live calls require TURN/STUN relay credentials (BLOCKED).",
)

@HiltViewModel
class CallsViewModel @Inject constructor() : ViewModel() {
    private val _uiState = MutableStateFlow<PikUiState<CallsUiData>>(PikUiState.Success(CallsUiData()))
    val uiState: StateFlow<PikUiState<CallsUiData>> = _uiState.asStateFlow()

    fun startCall(calleeUserId: String, videoEnabled: Boolean) {
        if (calleeUserId.isBlank()) return
        // Fail closed honestly until WebRTC STUN/TURN/SFU credentials are provisioned (AGENTS.md).
        _uiState.value = PikUiState.Success(
            CallsUiData(
                callState = CallState.IDLE,
                videoEnabled = videoEnabled,
                statusNotice = "BLOCKED: Live WebRTC call to $calleeUserId requires STUN/TURN/SFU relay credentials.",
            ),
        )
    }

    fun endCall() {
        _uiState.value = PikUiState.Success(
            CallsUiData(callState = CallState.ENDED, statusNotice = "Call ended."),
        )
    }
}
