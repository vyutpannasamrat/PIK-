package com.pik.feature.achievements

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pik.core.designsystem.PikUiState
import com.pik.domain.growth.AchievementBadgeItem
import com.pik.domain.growth.GrowthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AchievementsUiData(
    val earnedBadges: List<AchievementBadgeItem> = emptyList(),
)

@HiltViewModel
class AchievementsViewModel @Inject constructor(
    private val growthRepository: GrowthRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<PikUiState<AchievementsUiData>>(
        PikUiState.Success(AchievementsUiData()),
    )
    val uiState: StateFlow<PikUiState<AchievementsUiData>> = _uiState.asStateFlow()

    fun loadAchievements() {
        viewModelScope.launch {
            growthRepository.listSelfCareAndAchievements()
                .onSuccess { bundle ->
                    _uiState.value = PikUiState.Success(AchievementsUiData(earnedBadges = bundle.achievements))
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Error(err.message ?: "Unable to load achievements. Please retry.")
                }
        }
    }
}
