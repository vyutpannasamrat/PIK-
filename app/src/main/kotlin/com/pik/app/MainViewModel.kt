package com.pik.app

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.pik.core.navigation.PikTopLevelTab
import com.pik.domain.discovery.ConnectionMode
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

enum class YouSubScreen {
    ROOT,
    PROFILE_EDITOR,
    VERIFICATION,
    MATCHING_REQUESTS,
    COMMUNITIES,
    STORIES,
    CALLS,
    GIFTS,
    PROMISES,
    SELFCARE,
    ACHIEVEMENTS,
    SETTINGS,
    RELATIONSHIP_INSIGHTS,
    CONNECTION_PORTAL,
    DUO_WALLET,
    CONSENT_CENTRE,
    HELP_SUPPORT,
}

/**
 * Process-death-safe navigation and onboarding state holder (REM-009 / Report 4 / Report 12 #3).
 */
@HiltViewModel
class MainViewModel @Inject constructor(
    private val savedStateHandle: SavedStateHandle,
) : ViewModel() {

    val selectedTab: StateFlow<String> = savedStateHandle.getStateFlow(
        KEY_SELECTED_TAB,
        PikTopLevelTab.HOME.name,
    )

    val youSubScreen: StateFlow<String> = savedStateHandle.getStateFlow(
        KEY_YOU_SUB_SCREEN,
        YouSubScreen.ROOT.name,
    )

    val selectedModes: StateFlow<List<String>> = savedStateHandle.getStateFlow(
        KEY_SELECTED_MODES,
        listOf(ConnectionMode.FRIENDS.name),
    )

    fun selectTab(tab: PikTopLevelTab) {
        savedStateHandle[KEY_SELECTED_TAB] = tab.name
        if (tab != PikTopLevelTab.YOU) {
            savedStateHandle[KEY_YOU_SUB_SCREEN] = YouSubScreen.ROOT.name
        }
    }

    fun openYouSubScreen(subScreen: YouSubScreen) {
        savedStateHandle[KEY_YOU_SUB_SCREEN] = subScreen.name
    }

    fun persistOnboardingModes(modes: Set<ConnectionMode>) {
        val serialized = modes.map { it.name }.ifEmpty { listOf(ConnectionMode.FRIENDS.name) }
        savedStateHandle[KEY_SELECTED_MODES] = serialized
    }

    companion object {
        private const val KEY_SELECTED_TAB = "selected_tab"
        private const val KEY_YOU_SUB_SCREEN = "you_sub_screen"
        private const val KEY_SELECTED_MODES = "selected_modes"
    }
}
