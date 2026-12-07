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
    val callsAvailable: Boolean = false,
    val statusNotice: String = "Audio and video calls are unavailable during the college pilot (TURN relay deferred).",
)

@HiltViewModel
class CallsViewModel(
    private val turnConfigProvider: TurnConfigProvider,
) : ViewModel() {

    @Inject
    constructor() : this(DefaultDeferredTurnConfigProvider())

    private val _uiState = MutableStateFlow<PikUiState<CallsUiData>>(
        PikUiState.Success(
            CallsUiData(
                callsAvailable = turnConfigProvider.isTurnConfigured(),
                statusNotice = if (turnConfigProvider.isTurnConfigured()) {
                    "Ready."
                } else {
                    "Audio and video calls are unavailable during the college pilot (TURN relay deferred)."
                },
            ),
        ),
    )
    val uiState: StateFlow<PikUiState<CallsUiData>> = _uiState.asStateFlow()

    fun startCall(calleeUserId: String, videoEnabled: Boolean) {
        if (calleeUserId.isBlank()) return
        if (!turnConfigProvider.isTurnConfigured()) {
            _uiState.value = PikUiState.Success(
                CallsUiData(
                    callState = CallState.IDLE,
                    videoEnabled = false,
                    callsAvailable = false,
                    statusNotice = "Unavailable: Audio/video calling is deferred in college_pilot (no TURN relay configured).",
                ),
            )
            return
        }
        _uiState.value = PikUiState.Success(
            CallsUiData(
                callState = CallState.IDLE,
                videoEnabled = videoEnabled,
                callsAvailable = true,
                statusNotice = "Signalling client ready for $calleeUserId.",
            ),
        )
    }

    fun endCall() {
        _uiState.value = PikUiState.Success(
            CallsUiData(
                callState = CallState.ENDED,
                callsAvailable = turnConfigProvider.isTurnConfigured(),
                statusNotice = "Call ended.",
            ),
        )
    }
}
