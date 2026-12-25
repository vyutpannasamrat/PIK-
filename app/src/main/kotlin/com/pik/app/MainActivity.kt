package com.pik.app

import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.pik.core.designsystem.PikMotion
import com.pik.core.designsystem.PikTheme
import com.pik.core.designsystem.rememberReduceMotion
import com.pik.core.navigation.PikRoute
import com.pik.core.navigation.PikTopLevelTab
import com.pik.core.security.SecureScreenFlag
import com.pik.feature.achievements.AchievementsScreen
import com.pik.feature.authentication.AuthScreen
import com.pik.feature.calls.CallsScreen
import com.pik.feature.chat.ChatThreadScreen
import com.pik.feature.chat.InboxScreen
import com.pik.feature.connection.ConnectionPortalScreen
import com.pik.feature.discovery.DiscoverScreen
import com.pik.feature.expenses.DuoWalletScreen
import com.pik.feature.feed.HomeFeedScreen
import com.pik.feature.gifts.GiftsScreen
import com.pik.feature.intelligence.RelationshipInsightsScreen
import com.pik.feature.matching.MatchingScreen
import com.pik.feature.onboarding.OnboardingScreen
import com.pik.feature.profile.ProfileEditorScreen
import com.pik.feature.profile.YouDashboardScreen
import com.pik.feature.promises.PromisesScreen
import com.pik.feature.recommendations.ExploreScreen
import com.pik.feature.safety.ConsentCentreScreen
import com.pik.feature.selfcare.SelfCareScreen
import com.pik.feature.settings.SettingsScreen
import com.pik.feature.social.CommunitiesScreen
import com.pik.feature.stories.StoriesScreen
import com.pik.feature.support.HelpSupportScreen
import com.pik.feature.verification.VerificationScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val mainViewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        SecureScreenFlag.enable(this) // REM-013: Prevent screenshots/recents leakage on sensitive screens
        enableEdgeToEdge()
        preferHighRefreshRate()
        val updateMode = InAppUpdatePolicy.evaluate(
            installedVersionCode = 1,
            latestVersionCode = 1,
            minimumSecurityVersionCode = 1,
        )
        if (updateMode != UpdateEnforcementMode.NONE) {
            Log.i("PikUpdate", "Update enforcement evaluated: $updateMode")
        }
        setContent {
            PikTheme {
                PikNavRoot(mainViewModel = mainViewModel)
            }
        }
    }
}

@Composable
private fun PikNavRoot(mainViewModel: MainViewModel) {
    val navController = rememberNavController()
    val reduceMotion = rememberReduceMotion()
    NavHost(
        navController = navController,
        startDestination = PikRoute.Auth,
        enterTransition = { PikMotion.forwardEnter(reduceMotion) },
        exitTransition = { PikMotion.forwardExit(reduceMotion) },
        popEnterTransition = { PikMotion.popEnter(reduceMotion) },
        popExitTransition = { PikMotion.popExit(reduceMotion) },
    ) {
        composable<PikRoute.Auth> {
            AuthScreen(onContinueToOnboarding = { navController.navigate(PikRoute.Onboarding) })
        }
        composable<PikRoute.Onboarding> {
            OnboardingScreen(
                onComplete = { modes ->
                    mainViewModel.persistOnboardingModes(modes)
                    navController.navigate(PikRoute.Home) {
                        popUpTo<PikRoute.Auth> { inclusive = true }
                    }
                },
            )
        }
        composable<PikRoute.Home> {
            PikMainShell(
                mainViewModel = mainViewModel,
                onOpenConversation = { conversationId ->
                    navController.navigate(PikRoute.InboxThread(conversationId))
                },
            )
        }
        composable<PikRoute.InboxThread> { backStackEntry ->
            val route: PikRoute.InboxThread = backStackEntry.toRoute()
            ChatThreadScreen(
                conversationId = route.conversationId,
                onBack = { navController.popBackStack() },
            )
        }
    }
}

@Composable
private fun PikMainShell(
    mainViewModel: MainViewModel,
    onOpenConversation: (String) -> Unit,
) {
    val selectedTabName by mainViewModel.selectedTab.collectAsStateWithLifecycle()
    val youSubScreenName by mainViewModel.youSubScreen.collectAsStateWithLifecycle()

    val selectedTab = PikTopLevelTab.entries.firstOrNull { it.name == selectedTabName } ?: PikTopLevelTab.HOME
    val youSubScreen = YouSubScreen.entries.firstOrNull { it.name == youSubScreenName } ?: YouSubScreen.ROOT
    val reduceMotion = rememberReduceMotion()
    val haptic = LocalHapticFeedback.current

    BackHandler(enabled = selectedTab == PikTopLevelTab.YOU && youSubScreen != YouSubScreen.ROOT) {
        mainViewModel.openYouSubScreen(YouSubScreen.ROOT) // REM-063
    }

    Scaffold(
        bottomBar = {
            NavigationBar {
                PikTopLevelTab.entries.forEach { tab ->
                    NavigationBarItem(
                        selected = tab == selectedTab,
                        onClick = {
                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            mainViewModel.selectTab(tab)
                        },
                        icon = { Text(tab.label.take(1)) },
                        label = { Text(tab.label) },
                        modifier = Modifier.semantics { contentDescription = "Tab ${tab.label}" },
                    )
                }
            }
        },
    ) { innerPadding ->
        val modifier = Modifier.fillMaxSize().padding(innerPadding)
        Crossfade(
            targetState = selectedTab,
            animationSpec = PikMotion.tabAnimationSpec(reduceMotion),
            label = "PikMainTabCrossfade",
        ) { activeTab ->
            when (activeTab) {
            PikTopLevelTab.HOME -> HomeFeedScreen(modifier = modifier)
            PikTopLevelTab.DISCOVER -> DiscoverScreen(modifier = modifier)
            PikTopLevelTab.CREATE -> CreateHubScreen(
                onOpenChat = { mainViewModel.selectTab(PikTopLevelTab.INBOX) },
                onOpenFeed = { mainViewModel.selectTab(PikTopLevelTab.HOME) },
                onOpenStories = {
                    mainViewModel.selectTab(PikTopLevelTab.YOU)
                    mainViewModel.openYouSubScreen(YouSubScreen.STORIES)
                },
                onOpenCommunities = {
                    mainViewModel.selectTab(PikTopLevelTab.YOU)
                    mainViewModel.openYouSubScreen(YouSubScreen.COMMUNITIES)
                },
                modifier = modifier,
            )
            PikTopLevelTab.INBOX -> InboxScreen(
                onOpenConversation = onOpenConversation,
                modifier = modifier,
            )
            PikTopLevelTab.EXPLORE -> ExploreScreen(modifier = modifier)
            PikTopLevelTab.YOU -> when (youSubScreen) {
                YouSubScreen.ROOT -> YouDashboardScreen(
                    onOpenConnectionPortal = { mainViewModel.openYouSubScreen(YouSubScreen.CONNECTION_PORTAL) },
                    onOpenDuoWallet = { mainViewModel.openYouSubScreen(YouSubScreen.DUO_WALLET) },
                    onOpenConsentCentre = { mainViewModel.openYouSubScreen(YouSubScreen.CONSENT_CENTRE) },
                    onOpenHelpSupport = { mainViewModel.openYouSubScreen(YouSubScreen.HELP_SUPPORT) },
                    onOpenProfileEditor = { mainViewModel.openYouSubScreen(YouSubScreen.PROFILE_EDITOR) },
                    onOpenMatchingRequests = { mainViewModel.openYouSubScreen(YouSubScreen.MATCHING_REQUESTS) },
                    onOpenCommunities = { mainViewModel.openYouSubScreen(YouSubScreen.COMMUNITIES) },
                    onOpenGifts = { mainViewModel.openYouSubScreen(YouSubScreen.GIFTS) },
                    onOpenPromises = { mainViewModel.openYouSubScreen(YouSubScreen.PROMISES) },
                    onOpenSelfCare = { mainViewModel.openYouSubScreen(YouSubScreen.SELFCARE) },
                    onOpenAchievements = { mainViewModel.openYouSubScreen(YouSubScreen.ACHIEVEMENTS) },
                    onOpenVerification = { mainViewModel.openYouSubScreen(YouSubScreen.VERIFICATION) },
                    onOpenStories = { mainViewModel.openYouSubScreen(YouSubScreen.STORIES) },
                    onOpenCalls = { mainViewModel.openYouSubScreen(YouSubScreen.CALLS) },
                    onOpenRelationshipInsights = { mainViewModel.openYouSubScreen(YouSubScreen.RELATIONSHIP_INSIGHTS) },
                    onOpenSettings = { mainViewModel.openYouSubScreen(YouSubScreen.SETTINGS) },
                    modifier = modifier,
                )
                YouSubScreen.VERIFICATION -> SubScreenWrapper(
                    onBack = { mainViewModel.openYouSubScreen(YouSubScreen.ROOT) },
                    modifier = modifier,
                ) { VerificationScreen() }
                YouSubScreen.PROMISES -> SubScreenWrapper(
                    onBack = { mainViewModel.openYouSubScreen(YouSubScreen.ROOT) },
                    modifier = modifier,
                ) { PromisesScreen() }
                YouSubScreen.SELFCARE -> SubScreenWrapper(
                    onBack = { mainViewModel.openYouSubScreen(YouSubScreen.ROOT) },
                    modifier = modifier,
                ) { SelfCareScreen() }
                YouSubScreen.ACHIEVEMENTS -> SubScreenWrapper(
                    onBack = { mainViewModel.openYouSubScreen(YouSubScreen.ROOT) },
                    modifier = modifier,
                ) { AchievementsScreen() }
                YouSubScreen.STORIES -> SubScreenWrapper(
                    onBack = { mainViewModel.openYouSubScreen(YouSubScreen.ROOT) },
                    modifier = modifier,
                ) { StoriesScreen() }
                YouSubScreen.CALLS -> SubScreenWrapper(
                    onBack = { mainViewModel.openYouSubScreen(YouSubScreen.ROOT) },
                    modifier = modifier,
                ) { CallsScreen() }
                YouSubScreen.RELATIONSHIP_INSIGHTS -> SubScreenWrapper(
                    onBack = { mainViewModel.openYouSubScreen(YouSubScreen.ROOT) },
                    modifier = modifier,
                ) { RelationshipInsightsScreen() }
                YouSubScreen.PROFILE_EDITOR -> SubScreenWrapper(
                    onBack = { mainViewModel.openYouSubScreen(YouSubScreen.ROOT) },
                    modifier = modifier,
                ) { ProfileEditorScreen() }
                YouSubScreen.MATCHING_REQUESTS -> SubScreenWrapper(
                    onBack = { mainViewModel.openYouSubScreen(YouSubScreen.ROOT) },
                    modifier = modifier,
                ) { MatchingScreen() }
                YouSubScreen.COMMUNITIES -> SubScreenWrapper(
                    onBack = { mainViewModel.openYouSubScreen(YouSubScreen.ROOT) },
                    modifier = modifier,
                ) { CommunitiesScreen() }
                YouSubScreen.GIFTS -> SubScreenWrapper(
                    onBack = { mainViewModel.openYouSubScreen(YouSubScreen.ROOT) },
                    modifier = modifier,
                ) { GiftsScreen() }
                YouSubScreen.SETTINGS -> SubScreenWrapper(
                    onBack = { mainViewModel.openYouSubScreen(YouSubScreen.ROOT) },
                    modifier = modifier,
                ) {
                    SettingsScreen(
                        onRequestAccountDeletion = { mainViewModel.openYouSubScreen(YouSubScreen.CONSENT_CENTRE) },
                    )
                }
                YouSubScreen.CONNECTION_PORTAL -> SubScreenWrapper(
                    onBack = { mainViewModel.openYouSubScreen(YouSubScreen.ROOT) },
                    modifier = modifier,
                ) { ConnectionPortalScreen() }
                YouSubScreen.DUO_WALLET -> SubScreenWrapper(
                    onBack = { mainViewModel.openYouSubScreen(YouSubScreen.ROOT) },
                    modifier = modifier,
                ) { DuoWalletScreen() }
                YouSubScreen.CONSENT_CENTRE -> SubScreenWrapper(
                    onBack = { mainViewModel.openYouSubScreen(YouSubScreen.ROOT) },
                    modifier = modifier,
                ) { ConsentCentreScreen() }
                YouSubScreen.HELP_SUPPORT -> SubScreenWrapper(
                    onBack = { mainViewModel.openYouSubScreen(YouSubScreen.ROOT) },
                    modifier = modifier,
                ) {
                    HelpSupportScreen(
                        onOpenConsentCentre = { mainViewModel.openYouSubScreen(YouSubScreen.CONSENT_CENTRE) },
                    )
                }
            }
        }
        }
    }
}

@Composable
private fun SubScreenWrapper(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val backLabel = stringResource(R.string.back_to_you)
    Column(modifier = modifier) {
        OutlinedButton(
            onClick = onBack,
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .sizeIn(minWidth = 48.dp, minHeight = 48.dp)
                .semantics { contentDescription = backLabel },
        ) {
            Text(backLabel)
        }
        content()
    }
}

@Composable
private fun CreateHubScreen(
    onOpenChat: () -> Unit,
    onOpenFeed: () -> Unit,
    onOpenStories: () -> Unit,
    onOpenCommunities: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(stringResource(R.string.create_title), style = MaterialTheme.typography.headlineSmall)
        Text(stringResource(R.string.create_subtitle))
        Button(
            onClick = onOpenFeed,
            modifier = Modifier.sizeIn(minWidth = 48.dp, minHeight = 48.dp),
        ) {
            Text("Create Social Post")
        }
        OutlinedButton(
            onClick = onOpenStories,
            modifier = Modifier.sizeIn(minWidth = 48.dp, minHeight = 48.dp),
        ) {
            Text("Share a Story")
        }
        OutlinedButton(
            onClick = onOpenCommunities,
            modifier = Modifier.sizeIn(minWidth = 48.dp, minHeight = 48.dp),
        ) {
            Text("Start a Community")
        }
        OutlinedButton(
            onClick = onOpenChat,
            modifier = Modifier.sizeIn(minWidth = 48.dp, minHeight = 48.dp),
        ) {
            Text(stringResource(R.string.start_pik_chat_moment))
        }
    }
}

private fun ComponentActivity.preferHighRefreshRate() {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        val activeDisplay = display ?: return
        val currentMode = activeDisplay.mode
        val highestMode = activeDisplay.supportedModes
            .filter { it.physicalWidth == currentMode.physicalWidth && it.physicalHeight == currentMode.physicalHeight }
            .maxByOrNull { it.refreshRate }
        if (highestMode != null && highestMode.modeId != currentMode.modeId) {
            val params = window.attributes
            params.preferredDisplayModeId = highestMode.modeId
            window.attributes = params
        }
    }
}
