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
    val savedPostIds: Set<String> = emptySet(),
    val stories: List<SocialStory> = emptyList(),
    val showingSavedOnly: Boolean = false,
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
        val prev = current()
        viewModelScope.launch {
            val feedRes = socialRepository.getFeed(mode)
            val storiesRes = socialRepository.listStories()
            if (feedRes.isFailure && storiesRes.isFailure) {
                _uiState.value = PikUiState.Error(
                    feedRes.exceptionOrNull()?.message ?: "Unable to load feed. Please retry.",
                )
                return@launch
            }
            _uiState.value = PikUiState.Success(
                prev.copy(
                    activeMode = mode,
                    posts = feedRes.getOrDefault(prev.posts),
                    stories = storiesRes.getOrDefault(prev.stories),
                    statusMessage = if (feedRes.isFailure) "Stories loaded; feed unavailable." else null,
                ),
            )
        }
    }

    fun toggleSavedFilter() {
        val prev = current()
        if (prev.showingSavedOnly) {
            _uiState.value = PikUiState.Success(prev.copy(showingSavedOnly = false))
            refresh(prev.activeMode)
            return
        }
        viewModelScope.launch {
            socialRepository.listSavedPosts()
                .onSuccess { saved ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(
                            showingSavedOnly = true,
                            posts = saved,
                            savedPostIds = saved.mapTo(mutableSetOf()) { it.id },
                        ),
                    )
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Success(prev.copy(statusMessage = err.message ?: "Failed to load saved posts."))
                }
        }
    }

    fun createPost(body: String, audience: SocialAudience) {
        if (body.isBlank()) return
        val prev = current()
        viewModelScope.launch {
            socialRepository.createPost(body.trim(), audience, prev.activeMode)
                .onSuccess { post ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(posts = listOf(post) + prev.posts, statusMessage = "Posted"),
                    )
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Success(prev.copy(statusMessage = err.message ?: "Failed to post."))
                }
        }
    }

    fun editPost(postId: String, body: String) {
        if (body.isBlank()) return
        val prev = current()
        viewModelScope.launch {
            socialRepository.editPost(postId, body.trim())
                .onSuccess { updated ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(
                            posts = prev.posts.map { if (it.id == postId) updated else it },
                            statusMessage = "Post updated",
                        ),
                    )
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Success(prev.copy(statusMessage = err.message ?: "Only the author can edit this post."))
                }
        }
    }

    fun deletePost(postId: String) {
        val prev = current()
        viewModelScope.launch {
            socialRepository.deletePost(postId)
                .onSuccess {
                    _uiState.value = PikUiState.Success(
                        prev.copy(
                            posts = prev.posts.filterNot { it.id == postId },
                            savedPostIds = prev.savedPostIds - postId,
                            statusMessage = "Post deleted",
                        ),
                    )
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Success(prev.copy(statusMessage = err.message ?: "Only the author can delete this post."))
                }
        }
    }

    fun savePost(postId: String) {
        val prev = current()
        viewModelScope.launch {
            socialRepository.savePost(postId)
                .onSuccess { ids ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(savedPostIds = ids.toSet(), statusMessage = "Saved"),
                    )
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Success(prev.copy(statusMessage = err.message ?: "Unable to save post."))
                }
        }
    }

    fun react(postId: String, reaction: PrimaryReaction) {
        val prev = current()
        viewModelScope.launch {
            socialRepository.reactToPost(postId, reaction)
                .onSuccess { updated ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(posts = prev.posts.map { if (it.id == postId) updated else it }),
                    )
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(statusMessage = err.message ?: "Failed to save reaction."),
                    )
                }
        }
    }

    fun addComment(postId: String, body: String) {
        if (body.isBlank()) return
        val prev = current()
        viewModelScope.launch {
            socialRepository.addComment(postId, body.trim())
                .onSuccess { comment ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(
                            posts = prev.posts.map {
                                if (it.id == postId) it.copy(comments = it.comments + comment) else it
                            },
                            statusMessage = "Comment posted",
                        ),
                    )
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(statusMessage = err.message ?: "Failed to add comment."),
                    )
                }
        }
    }
}
