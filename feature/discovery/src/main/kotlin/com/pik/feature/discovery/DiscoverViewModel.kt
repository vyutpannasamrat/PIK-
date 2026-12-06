package com.pik.feature.discovery

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pik.core.designsystem.PikUiState
import com.pik.domain.discovery.ConnectionMode
import com.pik.domain.discovery.DiscoveryCandidate
import com.pik.domain.discovery.DiscoveryPreferences
import com.pik.domain.discovery.DiscoveryRepository
import com.pik.domain.discovery.MatchingRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DiscoverUiData(
    val activeMode: ConnectionMode = ConnectionMode.FRIENDS,
    val searchQuery: String = "",
    val locationOptIn: Boolean = false,
    val maxDistanceKm: Double = 25.0,
    val sameProfessionOnly: Boolean = false,
    val datingConsentGranted: Boolean = false,
    val blockedUserIds: Set<String> = emptySet(),
    val candidates: List<DiscoveryCandidate> = emptyList(),
    val previewCandidate: DiscoveryCandidate? = null,
    val statusMessage: String? = null,
)

@HiltViewModel
class DiscoverViewModel @Inject constructor(
    private val discoveryRepository: DiscoveryRepository,
    private val matchingRepository: MatchingRepository,
) : ViewModel() {

    private val policyFilter = DiscoveryPolicyFilter()
    private val _uiState = MutableStateFlow<PikUiState<DiscoverUiData>>(
        PikUiState.Success(DiscoverUiData()),
    )
    val uiState: StateFlow<PikUiState<DiscoverUiData>> = _uiState.asStateFlow()

    private fun current(): DiscoverUiData =
        (_uiState.value as? PikUiState.Success)?.data ?: DiscoverUiData()

    fun loadCandidates(seedCandidates: List<DiscoveryCandidate>) {
        val data = current()
        val prefs = DiscoveryPreferences(
            activeMode = data.activeMode,
            maxDistanceKm = if (data.locationOptIn) data.maxDistanceKm else null,
            sameProfessionOnly = data.sameProfessionOnly,
            locationOptIn = data.locationOptIn,
            searchQuery = data.searchQuery,
        )
        viewModelScope.launch {
            discoveryRepository.discoverCandidates(
                preferences = prefs,
                candidates = seedCandidates,
                blockedUserIds = data.blockedUserIds,
                datingConsentGranted = data.datingConsentGranted,
            ).onSuccess { remote ->
                _uiState.value = PikUiState.Success(data.copy(candidates = remote, statusMessage = null))
            }.onFailure {
                // Local deterministic policy filter fallback when offline/unauthenticated
                val localFiltered = policyFilter.filterEligibleCandidates(
                    candidates = seedCandidates,
                    blockedUserIds = data.blockedUserIds,
                    preferences = prefs,
                ).filter { c ->
                    data.searchQuery.isBlank() ||
                        c.displayName.contains(data.searchQuery, ignoreCase = true) ||
                        c.city.contains(data.searchQuery, ignoreCase = true) ||
                        c.sharedInterests.any { it.contains(data.searchQuery, ignoreCase = true) }
                }
                _uiState.value = PikUiState.Success(data.copy(candidates = localFiltered))
            }
        }
    }

    fun selectMode(mode: ConnectionMode, seedCandidates: List<DiscoveryCandidate>) {
        _uiState.value = PikUiState.Success(current().copy(activeMode = mode, statusMessage = null))
        loadCandidates(seedCandidates)
    }

    fun updateSearch(query: String, seedCandidates: List<DiscoveryCandidate>) {
        _uiState.value = PikUiState.Success(current().copy(searchQuery = query))
        loadCandidates(seedCandidates)
    }

    fun toggleLocationOptIn(optIn: Boolean, seedCandidates: List<DiscoveryCandidate>) {
        _uiState.value = PikUiState.Success(current().copy(locationOptIn = optIn))
        loadCandidates(seedCandidates)
    }

    fun toggleSameProfession(sameOnly: Boolean, seedCandidates: List<DiscoveryCandidate>) {
        _uiState.value = PikUiState.Success(current().copy(sameProfessionOnly = sameOnly))
        loadCandidates(seedCandidates)
    }

    fun setDatingConsent(granted: Boolean, seedCandidates: List<DiscoveryCandidate>) {
        _uiState.value = PikUiState.Success(current().copy(datingConsentGranted = granted))
        loadCandidates(seedCandidates)
    }

    fun openPreview(candidate: DiscoveryCandidate?) {
        _uiState.value = PikUiState.Success(current().copy(previewCandidate = candidate))
    }

    fun blockCandidate(userId: String, seedCandidates: List<DiscoveryCandidate>) {
        val data = current()
        _uiState.value = PikUiState.Success(
            data.copy(blockedUserIds = data.blockedUserIds + userId, previewCandidate = null),
        )
        loadCandidates(seedCandidates)
    }

    fun sendConnectionRequest(targetUserId: String) {
        val data = current()
        viewModelScope.launch {
            matchingRepository.sendConnectionRequest(targetUserId, data.activeMode)
                .onSuccess { outcome ->
                    _uiState.value = PikUiState.Success(
                        data.copy(
                            statusMessage = if (outcome == "MUTUAL_MATCH_CREATED") {
                                "Mutual match created!"
                            } else {
                                "Connection request sent."
                            },
                            previewCandidate = null,
                        ),
                    )
                }
                .onFailure {
                    _uiState.value = PikUiState.Success(
                        data.copy(statusMessage = "Unable to send request right now."),
                    )
                }
        }
    }
}
