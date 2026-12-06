package com.pik.feature.social

import com.pik.core.designsystem.PikUiState
import com.pik.domain.discovery.ConnectionMode
import com.pik.domain.social.CommunityGroup
import com.pik.domain.social.GroupPost
import com.pik.domain.social.GroupPrivacy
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
class CommunitiesViewModelTest {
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
    fun `createGroup and joinAndOpenGroup load group discussion`() = runTest {
        val group = CommunityGroup("g1", "Book Club", "", GroupPrivacy.PUBLIC, ConnectionMode.FRIENDS, 1)
        val gPost = GroupPost("gp1", "g1", "u1", "First book!", "2026-12-06T00:00:00Z")
        coEvery { socialRepo.createGroup("Book Club", "", GroupPrivacy.PUBLIC, ConnectionMode.FRIENDS) } returns Result.success(group)
        coEvery { socialRepo.joinGroup("g1") } returns Result.success(group)
        coEvery { socialRepo.listGroupPosts("g1") } returns Result.success(listOf(gPost))

        val vm = CommunitiesViewModel(socialRepo)
        vm.createGroup("Book Club", "", GroupPrivacy.PUBLIC, ConnectionMode.FRIENDS)
        advanceUntilIdle()
        assertEquals(1, (vm.uiState.value as PikUiState.Success).data.groups.size)

        vm.joinAndOpenGroup("g1")
        advanceUntilIdle()
        assertEquals(1, (vm.uiState.value as PikUiState.Success).data.selectedGroupPosts.size)
    }
}
