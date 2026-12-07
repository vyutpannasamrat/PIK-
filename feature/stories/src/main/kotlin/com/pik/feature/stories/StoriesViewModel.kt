package com.pik.feature.stories

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pik.core.designsystem.PikUiState
import com.pik.domain.social.SocialAudience
import com.pik.domain.social.SocialRepository
import com.pik.domain.social.SocialStory
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class StoriesUiData(
    val stories: List<SocialStory> = emptyList(),
    val statusMessage: String? = null,
)

@HiltViewModel
class StoriesViewModel @Inject constructor(
    private val socialRepository: SocialRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<PikUiState<StoriesUiData>>(PikUiState.Success(StoriesUiData()))
    val uiState: StateFlow<PikUiState<StoriesUiData>> = _uiState.asStateFlow()

    private fun current(): StoriesUiData =
        (_uiState.value as? PikUiState.Success)?.data ?: StoriesUiData()

    fun loadStories() {
        viewModelScope.launch {
            socialRepository.listStories().onSuccess { list ->
                _uiState.value = PikUiState.Success(current().copy(stories = list))
            }.onFailure {
                _uiState.value = PikUiState.Error("Failed to load 24-hour stories.")
            }
        }
    }

    fun postStory(caption: String) {
        if (caption.isBlank()) return
        val prev = current()
        viewModelScope.launch {
            socialRepository.createStory(
                mediaKey = "text-moment",
                caption = caption.trim(),
                audience = SocialAudience.PUBLIC,
            ).onSuccess { created ->
                _uiState.value = PikUiState.Success(
                    prev.copy(
                        stories = listOf(created) + prev.stories,
                        statusMessage = "24-hour story published",
                    ),
                )
            }.onFailure {
                _uiState.value = PikUiState.Error("Failed to publish story.")
            }
        }
    }
}
