package com.pik.feature.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pik.core.designsystem.PikUiState
import com.pik.domain.discovery.ConnectionMode
import com.pik.domain.profile.ModeConfig
import com.pik.domain.profile.ProfileRepository
import com.pik.domain.profile.ProfileVisibility
import com.pik.domain.profile.UserProfile
import com.pik.domain.questionnaire.ProfileMetrics
import com.pik.domain.questionnaire.QuestionItem
import com.pik.domain.questionnaire.QuestionResponse
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ProfileEditorUiData(
    val profile: UserProfile? = null,
    val nextQuestion: QuestionItem? = null,
    val metrics: ProfileMetrics = ProfileMetrics(0.0, 0.0, 0.0, 0.0),
    val statusMessage: String? = null,
)

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val profileRepository: ProfileRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<PikUiState<ProfileEditorUiData>>(PikUiState.Loading)
    val uiState: StateFlow<PikUiState<ProfileEditorUiData>> = _uiState.asStateFlow()

    private fun current(): ProfileEditorUiData =
        (_uiState.value as? PikUiState.Success)?.data ?: ProfileEditorUiData()

    fun loadProfileAndQuestion() {
        _uiState.value = PikUiState.Loading
        viewModelScope.launch {
            val profileResult = profileRepository.getOwnProfile()
            val questionResult = profileRepository.getNextQuestion()
            if (profileResult.isSuccess) {
                _uiState.value = PikUiState.Success(
                    ProfileEditorUiData(
                        profile = profileResult.getOrNull(),
                        nextQuestion = questionResult.getOrNull()?.question,
                        metrics = questionResult.getOrNull()?.metrics ?: ProfileMetrics(0.0, 0.0, 0.0, 0.0),
                    ),
                )
            } else {
                _uiState.value = PikUiState.Error("Unable to load profile.")
            }
        }
    }

    fun saveProfile(
        displayName: String,
        bio: String,
        city: String,
        profession: String?,
        interestsCsv: String,
        visibility: ProfileVisibility,
    ) {
        val prev = current()
        val interests = interestsCsv.split(",").map { it.trim() }.filter { it.isNotEmpty() }
        viewModelScope.launch {
            profileRepository.updateOwnProfile(displayName, bio, city, profession, interests, visibility)
                .onSuccess { updated ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(profile = updated, statusMessage = "Profile saved (${updated.completionPercent}% complete)."),
                    )
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(statusMessage = err.message ?: "Failed to save profile."),
                    )
                }
        }
    }

    fun movePhotoUp(photoId: String) {
        val prev = current()
        val photos = prev.profile?.photos ?: return
        val idx = photos.indexOfFirst { it.id == photoId }
        if (idx <= 0) return
        val ids = photos.map { it.id }.toMutableList().apply {
            val item = removeAt(idx)
            add(idx - 1, item)
        }
        viewModelScope.launch {
            profileRepository.reorderPhotos(ids)
                .onSuccess { reordered ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(profile = prev.profile.copy(photos = reordered), statusMessage = "Photo order updated"),
                    )
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(statusMessage = err.message ?: "Failed to reorder photos."),
                    )
                }
        }
    }

    fun deletePhoto(photoId: String) {
        val prev = current()
        val profile = prev.profile ?: return
        viewModelScope.launch {
            profileRepository.deletePhoto(photoId)
                .onSuccess { remaining ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(profile = profile.copy(photos = remaining), statusMessage = "Photo removed"),
                    )
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(statusMessage = err.message ?: "Failed to remove photo."),
                    )
                }
        }
    }

    fun configureMode(
        mode: ConnectionMode,
        enabled: Boolean,
        consentGranted: Boolean,
        visibility: ProfileVisibility,
        distanceKm: Int,
        sameProfessionOnly: Boolean,
    ) {
        val prev = current()
        val profile = prev.profile ?: return
        viewModelScope.launch {
            profileRepository.configureMode(mode, enabled, consentGranted, visibility, distanceKm, sameProfessionOnly)
                .onSuccess { updatedModes: Map<ConnectionMode, ModeConfig> ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(
                            profile = profile.copy(
                                friendsModeEnabled = updatedModes[ConnectionMode.FRIENDS]?.enabled == true,
                                datingModeEnabled = updatedModes[ConnectionMode.DATING]?.enabled == true,
                                casualModeEnabled = updatedModes[ConnectionMode.CASUAL]?.enabled == true,
                                modeConfigs = updatedModes,
                            ),
                            statusMessage = "${mode.name} mode updated.",
                        ),
                    )
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(statusMessage = err.message ?: "Unable to update ${mode.name} mode."),
                    )
                }
        }
    }

    fun answerQuestion(questionId: String, selectedOption: String) {
        val prev = current()
        viewModelScope.launch {
            profileRepository.submitQuestionResponse(
                QuestionResponse(questionId = questionId, selectedValues = listOf(selectedOption), skipped = false),
            ).onSuccess { metrics ->
                val nextRes = profileRepository.getNextQuestion()
                _uiState.value = PikUiState.Success(
                    prev.copy(
                        nextQuestion = nextRes.getOrNull()?.question,
                        metrics = metrics,
                        statusMessage = if (nextRes.isFailure) "Answer saved; next question unavailable." else "Answer saved",
                    ),
                )
            }.onFailure { err ->
                _uiState.value = PikUiState.Success(
                    prev.copy(statusMessage = err.message ?: "Failed to submit answer."),
                )
            }
        }
    }

    fun skipQuestion(questionId: String) {
        val prev = current()
        viewModelScope.launch {
            profileRepository.submitQuestionResponse(
                QuestionResponse(questionId = questionId, skipped = true),
            ).onSuccess { metrics ->
                val nextRes = profileRepository.getNextQuestion()
                _uiState.value = PikUiState.Success(
                    prev.copy(
                        nextQuestion = nextRes.getOrNull()?.question,
                        metrics = metrics,
                        statusMessage = if (nextRes.isFailure) "Skipped; next question unavailable." else "Question skipped",
                    ),
                )
            }.onFailure { err ->
                _uiState.value = PikUiState.Success(
                    prev.copy(statusMessage = err.message ?: "Failed to skip question."),
                )
            }
        }
    }
}
