package com.pik.feature.feed

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pik.core.designsystem.PikUiState
import com.pik.domain.chat.PrimaryReaction
import com.pik.domain.discovery.ConnectionMode
import com.pik.domain.social.FeedPost
import com.pik.domain.social.SocialAudience
import com.pik.domain.social.SocialRepository
import com.pik.domain.social.SocialStory
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class FeedUiData(
    val activeMode: ConnectionMode = ConnectionMode.FRIENDS,
    val posts: List<FeedPost> = emptyList(),
    val stories: List<SocialStory> = emptyList(),
    val statusMessage: String? = null,
)

@HiltViewModel
class FeedViewModel @Inject constructor(
    private val socialRepository: SocialRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<PikUiState<FeedUiData>>(PikUiState.Success(FeedUiData()))
    val uiState: StateFlow<PikUiState<FeedUiData>> = _uiState.asStateFlow()

    private fun current(): FeedUiData =
        (_uiState.value as? PikUiState.Success)?.data ?: FeedUiData()

    fun refresh(mode: ConnectionMode = current().activeMode) {
        viewModelScope.launch {
            val feed = socialRepository.getFeed(mode).getOrNull() ?: current().posts
            val stories = socialRepository.listStories().getOrNull() ?: current().stories
            _uiState.value = PikUiState.Success(
                current().copy(activeMode = mode, posts = feed, stories = stories),
            )
        }
    }

    fun createPost(body: String, audience: SocialAudience) {
        if (body.isBlank()) return
        val prev = current()
        viewModelScope.launch {
            socialRepository.createPost(body.trim(), audience, prev.activeMode).onSuccess { post ->
                _uiState.value = PikUiState.Success(
                    prev.copy(posts = listOf(post) + prev.posts, statusMessage = "Posted"),
                )
            }
        }
    }

    fun react(postId: String, reaction: PrimaryReaction) {
        val prev = current()
        viewModelScope.launch {
            socialRepository.reactToPost(postId, reaction).onSuccess { updated ->
                _uiState.value = PikUiState.Success(
                    prev.copy(posts = prev.posts.map { if (it.id == postId) updated else it }),
                )
            }
        }
    }

    fun addComment(postId: String, body: String) {
        if (body.isBlank()) return
        val prev = current()
        viewModelScope.launch {
            socialRepository.addComment(postId, body.trim()).onSuccess { comment ->
                _uiState.value = PikUiState.Success(
                    prev.copy(
                        posts = prev.posts.map {
                            if (it.id == postId) it.copy(comments = it.comments + comment) else it
                        },
                    ),
                )
            }
        }
    }
}
