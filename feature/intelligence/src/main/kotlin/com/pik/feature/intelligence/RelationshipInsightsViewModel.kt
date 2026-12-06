package com.pik.feature.intelligence

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pik.core.designsystem.PikUiState
import com.pik.domain.settings.RelationshipInsightSummary
import com.pik.domain.settings.SettingsAndAnalyticsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RelationshipInsightsViewModel @Inject constructor(
    private val repository: SettingsAndAnalyticsRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<PikUiState<RelationshipInsightSummary>>(PikUiState.Loading)
    val uiState: StateFlow<PikUiState<RelationshipInsightSummary>> = _uiState.asStateFlow()

    fun loadInsights(consentGranted: Boolean, viewerSentCount: Int, otherSentCount: Int) {
        if (!consentGranted) {
            _uiState.value = PikUiState.Error("Analytics consent is required.")
            return
        }
        _uiState.value = PikUiState.Loading
        viewModelScope.launch {
            repository.fetchRelationshipInsights(true, viewerSentCount, otherSentCount)
                .onSuccess { summary -> _uiState.value = PikUiState.Success(summary) }
                .onFailure { _uiState.value = PikUiState.Error("Unable to load deterministic insights.") }
        }
    }
}
