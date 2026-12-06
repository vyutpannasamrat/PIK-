package com.pik.feature.profile

import com.pik.core.designsystem.PikUiState
import com.pik.domain.discovery.ConnectionMode
import com.pik.domain.profile.ModeConfig
import com.pik.domain.profile.NextQuestionResult
import com.pik.domain.profile.ProfileRepository
import com.pik.domain.profile.ProfileVisibility
import com.pik.domain.profile.UserProfile
import com.pik.domain.profile.VerificationState
import com.pik.domain.profile.VerificationStatus
import com.pik.domain.questionnaire.ProfileMetrics
import com.pik.domain.questionnaire.QuestionAnswerType
import com.pik.domain.questionnaire.QuestionItem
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
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ProfileViewModelTest {
    private val dispatcher = StandardTestDispatcher()
    private val repository: ProfileRepository = mockk()

    @Before
    fun setup() {
        Dispatchers.setMain(dispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `loadProfileAndQuestion and configureMode keep other modes isolated`() = runTest {
        val initialProfile = UserProfile(
            userId = "u1",
            username = "aarav",
            displayName = "Aarav",
            bio = "Coffee & hikes",
            city = "Bengaluru",
            profession = "Engineer",
            interests = listOf("hiking"),
            friendsModeEnabled = true,
            datingModeEnabled = false,
            casualModeEnabled = false,
            verification = VerificationState(
                VerificationStatus.VERIFIED,
                VerificationStatus.UNVERIFIED,
                VerificationStatus.UNVERIFIED,
            ),
            completionPercent = 85,
        )
        coEvery { repository.getOwnProfile() } returns Result.success(initialProfile)
        coEvery { repository.getNextQuestion(null) } returns Result.success(
            NextQuestionResult(
                question = QuestionItem("q1", "communication", "Style?", QuestionAnswerType.SINGLE_CHOICE, listOf("Direct")),
                metrics = ProfileMetrics(0.25, 0.4, 1.0, 1.0),
            ),
        )
        coEvery {
            repository.configureMode(ConnectionMode.DATING, true, true, ProfileVisibility.PUBLIC, 25, false)
        } returns Result.success(
            mapOf(
                ConnectionMode.FRIENDS to ModeConfig(ConnectionMode.FRIENDS, true, true, ProfileVisibility.PUBLIC),
                ConnectionMode.DATING to ModeConfig(ConnectionMode.DATING, true, true, ProfileVisibility.PUBLIC),
                ConnectionMode.CASUAL to ModeConfig(ConnectionMode.CASUAL, false, false, ProfileVisibility.HIDDEN),
            ),
        )

        val vm = ProfileViewModel(repository)
        vm.loadProfileAndQuestion()
        advanceUntilIdle()

        vm.configureMode(ConnectionMode.DATING, true, true, ProfileVisibility.PUBLIC, 25, false)
        advanceUntilIdle()

        val state = vm.uiState.value as PikUiState.Success
        assertTrue(state.data.profile?.datingModeEnabled == true)
        assertFalse(state.data.profile?.casualModeEnabled == true)
        assertEquals("q1", state.data.nextQuestion?.id)
    }
}
