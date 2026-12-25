package com.pik.feature.social

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pik.core.designsystem.PikUiState
import com.pik.domain.discovery.ConnectionMode
import com.pik.domain.social.CommunityGroup
import com.pik.domain.social.GroupPost
import com.pik.domain.social.GroupPrivacy
import com.pik.domain.social.SocialRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CommunitiesUiData(
    val groups: List<CommunityGroup> = emptyList(),
    val selectedGroupId: String? = null,
    val selectedGroupPosts: List<GroupPost> = emptyList(),
    val statusMessage: String? = null,
)

@HiltViewModel
class CommunitiesViewModel @Inject constructor(
    private val socialRepository: SocialRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<PikUiState<CommunitiesUiData>>(
        PikUiState.Success(CommunitiesUiData()),
    )
    val uiState: StateFlow<PikUiState<CommunitiesUiData>> = _uiState.asStateFlow()

    private fun current(): CommunitiesUiData =
        (_uiState.value as? PikUiState.Success)?.data ?: CommunitiesUiData()

    fun loadGroups() {
        viewModelScope.launch {
            socialRepository.listGroups()
                .onSuccess { groups ->
                    _uiState.value = PikUiState.Success(current().copy(groups = groups, statusMessage = null))
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Error(err.message ?: "Unable to load communities. Please retry.")
                }
        }
    }

    fun createGroup(name: String, description: String, privacy: GroupPrivacy, mode: ConnectionMode) {
        if (name.isBlank()) {
            _uiState.value = PikUiState.Success(current().copy(statusMessage = "Community name is required."))
            return
        }
        val prev = current()
        viewModelScope.launch {
            socialRepository.createGroup(name.trim(), description.trim(), privacy, mode)
                .onSuccess { group ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(groups = prev.groups + group, statusMessage = "Community created: ${group.name}"),
                    )
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(statusMessage = err.message ?: "Failed to create community."),
                    )
                }
        }
    }

    fun joinAndOpenGroup(groupId: String) {
        val prev = current()
        viewModelScope.launch {
            socialRepository.joinGroup(groupId)
                .onSuccess {
                    socialRepository.listGroupPosts(groupId)
                        .onSuccess { posts ->
                            _uiState.value = PikUiState.Success(
                                prev.copy(selectedGroupId = groupId, selectedGroupPosts = posts, statusMessage = null),
                            )
                        }
                        .onFailure { err ->
                            _uiState.value = PikUiState.Success(
                                prev.copy(
                                    selectedGroupId = groupId,
                                    statusMessage = err.message ?: "Joined community, but failed to load posts.",
                                ),
                            )
                        }
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(statusMessage = err.message ?: "Unable to join community."),
                    )
                }
        }
    }

    fun postInGroup(groupId: String, body: String) {
        if (body.isBlank()) return
        val prev = current()
        viewModelScope.launch {
            socialRepository.createGroupPost(groupId, body.trim())
                .onSuccess { post ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(selectedGroupPosts = prev.selectedGroupPosts + post, statusMessage = "Posted in community"),
                    )
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(statusMessage = err.message ?: "Failed to publish post."),
                    )
                }
        }
    }
}
