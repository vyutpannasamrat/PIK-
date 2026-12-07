package com.pik.feature.connection

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pik.core.designsystem.PikUiState
import com.pik.domain.connection.ConnectionRank
import com.pik.domain.connection.ConnectionState
import com.pik.domain.connection.ConnectionStatus
import com.pik.domain.growth.GrowthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ConnectionPortalUiData(
    val state: ConnectionState = ConnectionState("conn-1", ConnectionRank.FRIEND, ConnectionStatus.ACTIVE, false, false),
    val statusMessage: String? = null,
)

@HiltViewModel
class ConnectionPortalViewModel @Inject constructor(
    private val growthRepository: GrowthRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<PikUiState<ConnectionPortalUiData>>(
        PikUiState.Success(ConnectionPortalUiData()),
    )
    val uiState: StateFlow<PikUiState<ConnectionPortalUiData>> = _uiState.asStateFlow()

    private fun current(): ConnectionPortalUiData =
        (_uiState.value as? PikUiState.Success)?.data ?: ConnectionPortalUiData()

    fun requestRankTransition(
        userA: String,
        userB: String,
        targetRank: ConnectionRank,
        bothConfirmed: Boolean,
        confirmExclusive: Boolean = false,
    ) {
        val prev = current()
        viewModelScope.launch {
            growthRepository.transitionConnectionRank(
                connectionId = prev.state.connectionId,
                userA = userA,
                userB = userB,
                currentRank = prev.state.currentRank.name,
                targetRank = targetRank.name,
                bothConfirmed = bothConfirmed,
                confirmExclusive = confirmExclusive,
            ).onSuccess { res ->
                val resolvedRank = ConnectionRank.entries.firstOrNull { it.name == res.currentRank } ?: prev.state.currentRank
                _uiState.value = PikUiState.Success(
                    prev.copy(
                        state = prev.state.copy(
                            currentRank = resolvedRank,
                            exclusiveConfirmed = res.exclusiveConfirmed,
                            externalDiscoveryPaused = res.externalDiscoveryPaused,
                        ),
                        statusMessage = "Stage: ${resolvedRank.name} (${res.status})",
                    ),
                )
            }.onFailure {
                _uiState.value = PikUiState.Error("Unable to update connection rank on server.")
            }
        }
    }

    fun archiveBreakup() {
        val prev = current()
        _uiState.value = PikUiState.Success(
            prev.copy(
                state = ConnectionRankStateMachine.endConnectionToBreakupArchive(prev.state),
                statusMessage = "Connection moved to breakup archive (never silently deleted)",
            ),
        )
    }
}
