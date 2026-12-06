package com.pik.feature.matching

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pik.core.designsystem.PikUiState
import com.pik.domain.discovery.ConnectionRequest
import com.pik.domain.discovery.MatchingRepository
import com.pik.domain.discovery.MutualConnection
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MatchingUiData(
    val incoming: List<ConnectionRequest> = emptyList(),
    val outgoing: List<ConnectionRequest> = emptyList(),
    val matches: List<MutualConnection> = emptyList(),
    val statusMessage: String? = null,
)

@HiltViewModel
class MatchingViewModel @Inject constructor(
    private val matchingRepository: MatchingRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<PikUiState<MatchingUiData>>(PikUiState.Loading)
    val uiState: StateFlow<PikUiState<MatchingUiData>> = _uiState.asStateFlow()

    fun refresh() {
        _uiState.value = PikUiState.Loading
        viewModelScope.launch {
            val reqs = matchingRepository.listRequests()
            val matches = matchingRepository.listMatches()
            if (reqs.isSuccess && matches.isSuccess) {
                val bundle = reqs.getOrThrow()
                _uiState.value = PikUiState.Success(
                    MatchingUiData(
                        incoming = bundle.incoming,
                        outgoing = bundle.outgoing,
                        matches = matches.getOrThrow(),
                    ),
                )
            } else {
                _uiState.value = PikUiState.Error("Unable to load connection requests.")
            }
        }
    }

    fun respond(requestId: String, accept: Boolean) {
        viewModelScope.launch {
            matchingRepository.respondToRequest(requestId, accept).onSuccess {
                refresh()
            }
        }
    }

    fun cancel(requestId: String) {
        viewModelScope.launch {
            matchingRepository.cancelRequest(requestId).onSuccess {
                refresh()
            }
        }
    }
}
