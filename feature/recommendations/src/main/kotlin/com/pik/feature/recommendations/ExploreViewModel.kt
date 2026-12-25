package com.pik.feature.recommendations

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pik.core.designsystem.PikUiState
import com.pik.domain.commitments.CelebrationExperience
import com.pik.domain.financial.ExperienceProposal
import com.pik.domain.financial.ExperienceRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ExploreUiData(
    val proposals: List<ExperienceProposal> = emptyList(),
    val celebrations: List<CelebrationExperience> = emptyList(),
    val overlapScore: Double? = null,
    val statusMessage: String? = null,
)

@HiltViewModel
class ExploreViewModel @Inject constructor(
    private val experienceRepository: ExperienceRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<PikUiState<ExploreUiData>>(PikUiState.Success(ExploreUiData()))
    val uiState: StateFlow<PikUiState<ExploreUiData>> = _uiState.asStateFlow()

    private var lastLoadedData: ExploreUiData = ExploreUiData()

    private fun current(): ExploreUiData =
        (_uiState.value as? PikUiState.Success)?.data ?: lastLoadedData

    fun dismissError() {
        _uiState.value = PikUiState.Success(lastLoadedData)
    }

    fun loadProposals() {
        val prev = current()
        viewModelScope.launch {
            experienceRepository.listProposals()
                .onSuccess { list ->
                    val updated = prev.copy(proposals = list)
                    lastLoadedData = updated
                    _uiState.value = PikUiState.Success(updated)
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Error(err.message ?: "Unable to load proposals.")
                }
        }
    }

    fun computeOverlap(prefsA: List<String>, prefsB: List<String>) {
        val prev = current()
        viewModelScope.launch {
            experienceRepository.computeCelebrationOverlap(prefsA, prefsB)
                .onSuccess { score ->
                    val updated = prev.copy(
                        overlapScore = score,
                        statusMessage = "Celebration preference overlap (MOD-0008): ${(score * 100).toInt()}% (no belief data used)",
                    )
                    lastLoadedData = updated
                    _uiState.value = PikUiState.Success(updated)
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Error(err.message ?: "Unable to compute overlap.")
                }
        }
    }

    fun setPublicCelebrations(items: List<CelebrationExperience>) {
        val filtered = CelebrationCulturalFilter.filterForPublicDiscovery(items)
        val updated = current().copy(celebrations = filtered)
        lastLoadedData = updated
        _uiState.value = PikUiState.Success(updated)
    }

    fun proposeExperience(title: String, category: String, partnerUserId: String) {
        if (title.isBlank() || partnerUserId.isBlank()) {
            _uiState.value = PikUiState.Error("Title and partner ID are required.")
            return
        }
        val prev = current()
        _uiState.value = PikUiState.Loading
        viewModelScope.launch {
            experienceRepository.createProposal(title.trim(), category.trim(), partnerUserId.trim())
                .onSuccess { created ->
                    val updated = prev.copy(
                        proposals = prev.proposals + created,
                        statusMessage = "Proposal sent: ${created.title}",
                    )
                    lastLoadedData = updated
                    _uiState.value = PikUiState.Success(updated)
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Error(err.message ?: "Failed to create experience proposal.")
                }
        }
    }

    fun respondToProposal(proposalId: String, confirm: Boolean) {
        val prev = current()
        viewModelScope.launch {
            experienceRepository.respondProposal(proposalId, confirm)
                .onSuccess { updatedProposal ->
                    val updated = prev.copy(
                        proposals = prev.proposals.map { if (it.id == proposalId) updatedProposal else it },
                        statusMessage = if (confirm) "Proposal confirmed" else "Proposal declined",
                    )
                    lastLoadedData = updated
                    _uiState.value = PikUiState.Success(updated)
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Error(err.message ?: "Failed to update proposal.")
                }
        }
    }
}
