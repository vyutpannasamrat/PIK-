package com.pik.feature.feed

import com.pik.core.designsystem.PikUiState
import com.pik.domain.chat.PrimaryReaction
import com.pik.domain.discovery.ConnectionMode
import com.pik.domain.social.FeedPost
import com.pik.domain.social.SocialAudience
import com.pik.domain.social.SocialRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class FeedViewModelTest {
    private val dispatcher = StandardTestDispatcher()
    private val socialRepo: SocialRepository = mockk()

    @Before
    fun setup() {
        Dispatchers.setMain(dispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `createPost and react update feed state`() = runTest {
        val created = FeedPost("p1", "u1", ConnectionMode.FRIENDS, SocialAudience.PUBLIC, "Hello!", emptyMap(), emptyList(), "2026-12-06T00:00:00Z")
        val reacted = created.copy(reactionsByUser = mapOf("u1" to PrimaryReaction.ROSE))
        coEvery { socialRepo.createPost("Hello!", SocialAudience.PUBLIC, ConnectionMode.FRIENDS) } returns Result.success(created)
        coEvery { socialRepo.reactToPost("p1", PrimaryReaction.ROSE) } returns Result.success(reacted)

        val vm = FeedViewModel(socialRepo)
        vm.createPost("Hello!", SocialAudience.PUBLIC)
        advanceUntilIdle()
        assertEquals(1, (vm.uiState.value as PikUiState.Success).data.posts.size)

        vm.react("p1", PrimaryReaction.ROSE)
        advanceUntilIdle()
        assertEquals(PrimaryReaction.ROSE, (vm.uiState.value as PikUiState.Success).data.posts.first().reactionsByUser["u1"])
    }

    @Test
    fun `editPost, savePost, deletePost, and refresh error propagate cleanly`() = runTest {
        val created = FeedPost("p1", "u1", ConnectionMode.FRIENDS, SocialAudience.PUBLIC, "Hello!", emptyMap(), emptyList(), "2026-12-06T00:00:00Z")
        val edited = created.copy(body = "Hello Edited!")
        coEvery { socialRepo.createPost("Hello!", SocialAudience.PUBLIC, ConnectionMode.FRIENDS) } returns Result.success(created)
        coEvery { socialRepo.editPost("p1", "Hello Edited!", null) } returns Result.success(edited)
        coEvery { socialRepo.savePost("p1") } returns Result.success(listOf("p1"))
        coEvery { socialRepo.deletePost("p1") } returns Result.success(Unit)
        coEvery { socialRepo.getFeed(ConnectionMode.FRIENDS) } returns Result.failure(IllegalStateException("Network down"))
        coEvery { socialRepo.listStories() } returns Result.failure(IllegalStateException("Network down"))

        val vm = FeedViewModel(socialRepo)
        vm.createPost("Hello!", SocialAudience.PUBLIC)
        advanceUntilIdle()

        vm.editPost("p1", "Hello Edited!")
        advanceUntilIdle()
        assertEquals("Hello Edited!", (vm.uiState.value as PikUiState.Success).data.posts.single().body)

        vm.savePost("p1")
        advanceUntilIdle()
        assertEquals(setOf("p1"), (vm.uiState.value as PikUiState.Success).data.savedPostIds)

        vm.deletePost("p1")
        advanceUntilIdle()
        assertEquals(0, (vm.uiState.value as PikUiState.Success).data.posts.size)

        vm.refresh()
        advanceUntilIdle()
        assertEquals(true, vm.uiState.value is PikUiState.Error)
    }
}
