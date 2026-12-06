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
            socialRepository.listGroups().onSuccess { groups ->
                _uiState.value = PikUiState.Success(current().copy(groups = groups))
            }
        }
    }

    fun createGroup(name: String, description: String, privacy: GroupPrivacy, mode: ConnectionMode) {
        if (name.isBlank()) return
        val prev = current()
        viewModelScope.launch {
            socialRepository.createGroup(name.trim(), description.trim(), privacy, mode).onSuccess { group ->
                _uiState.value = PikUiState.Success(prev.copy(groups = prev.groups + group))
            }
        }
    }

    fun joinAndOpenGroup(groupId: String) {
        val prev = current()
        viewModelScope.launch {
            socialRepository.joinGroup(groupId).onSuccess {
                val posts = socialRepository.listGroupPosts(groupId).getOrNull() ?: emptyList()
                _uiState.value = PikUiState.Success(
                    prev.copy(selectedGroupId = groupId, selectedGroupPosts = posts),
                )
            }
        }
    }

    fun postInGroup(groupId: String, body: String) {
        if (body.isBlank()) return
        val prev = current()
        viewModelScope.launch {
            socialRepository.createGroupPost(groupId, body.trim()).onSuccess { post ->
                _uiState.value = PikUiState.Success(
                    prev.copy(selectedGroupPosts = prev.selectedGroupPosts + post),
                )
            }
        }
    }
}
