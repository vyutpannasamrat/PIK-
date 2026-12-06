package com.pik.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.pik.core.designsystem.PikTheme
import com.pik.core.navigation.PikTopLevelTab
import com.pik.feature.authentication.AuthScreen
import com.pik.feature.chat.ChatThreadScreen
import com.pik.feature.connection.ConnectionPortalScreen
import com.pik.feature.discovery.DiscoverScreen
import com.pik.feature.expenses.DuoWalletScreen
import com.pik.feature.feed.HomeFeedScreen
import com.pik.feature.onboarding.OnboardingScreen
import com.pik.feature.profile.YouDashboardScreen
import com.pik.feature.recommendations.ExploreScreen
import com.pik.feature.safety.ConsentCentreScreen
import dagger.hilt.android.AndroidEntryPoint

private enum class EntryStage { AUTH, ONBOARDING, MAIN }
private enum class YouSubScreen { ROOT, CONNECTION_PORTAL, DUO_WALLET, CONSENT_CENTRE }

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PikTheme {
                PikAppRoot()
            }
        }
    }
}

@Composable
private fun PikAppRoot() {
    var entryStage by remember { mutableStateOf(EntryStage.AUTH) }
    var selectedTab by remember { mutableStateOf(PikTopLevelTab.HOME) }
    var youSubScreen by remember { mutableStateOf(YouSubScreen.ROOT) }

    when (entryStage) {
        EntryStage.AUTH -> AuthScreen(onContinueToOnboarding = { entryStage = EntryStage.ONBOARDING })
        EntryStage.ONBOARDING -> OnboardingScreen(onComplete = { entryStage = EntryStage.MAIN })
        EntryStage.MAIN -> Scaffold(
            bottomBar = {
                NavigationBar {
                    PikTopLevelTab.entries.forEach { tab ->
                        NavigationBarItem(
                            selected = tab == selectedTab,
                            onClick = {
                                selectedTab = tab
                                if (tab != PikTopLevelTab.YOU) youSubScreen = YouSubScreen.ROOT
                            },
                            icon = { Text(tab.label.take(1)) },
                            label = { Text(tab.label) },
                        )
                    }
                }
            },
        ) { innerPadding ->
            val modifier = Modifier.fillMaxSize().padding(innerPadding)
            when (selectedTab) {
                PikTopLevelTab.HOME -> HomeFeedScreen(modifier = modifier)
                PikTopLevelTab.DISCOVER -> DiscoverScreen(modifier = modifier)
                PikTopLevelTab.CREATE -> CreateHubScreen(
                    onOpenChat = { selectedTab = PikTopLevelTab.INBOX },
                    modifier = modifier,
                )
                PikTopLevelTab.INBOX -> ChatThreadScreen(modifier = modifier)
                PikTopLevelTab.EXPLORE -> ExploreScreen(modifier = modifier)
                PikTopLevelTab.YOU -> when (youSubScreen) {
                    YouSubScreen.ROOT -> YouDashboardScreen(
                        onOpenConnectionPortal = { youSubScreen = YouSubScreen.CONNECTION_PORTAL },
                        onOpenDuoWallet = { youSubScreen = YouSubScreen.DUO_WALLET },
                        onOpenConsentCentre = { youSubScreen = YouSubScreen.CONSENT_CENTRE },
                        modifier = modifier,
                    )
                    YouSubScreen.CONNECTION_PORTAL -> SubScreenWrapper(
                        onBack = { youSubScreen = YouSubScreen.ROOT },
                        modifier = modifier,
                    ) { ConnectionPortalScreen() }
                    YouSubScreen.DUO_WALLET -> SubScreenWrapper(
                        onBack = { youSubScreen = YouSubScreen.ROOT },
                        modifier = modifier,
                    ) { DuoWalletScreen() }
                    YouSubScreen.CONSENT_CENTRE -> SubScreenWrapper(
                        onBack = { youSubScreen = YouSubScreen.ROOT },
                        modifier = modifier,
                    ) { ConsentCentreScreen() }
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
    Column(modifier = modifier) {
        OutlinedButton(onClick = onBack, modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
            Text("Back to You")
        }
        content()
    }
}

@Composable
private fun CreateHubScreen(
    onOpenChat: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Create", style = MaterialTheme.typography.headlineSmall)
        Text("Share a Post, Story, Reel, Pik Moment, or Mutual Activity Proposal.")
        Button(onClick = onOpenChat) { Text("Start a Pik Chat Moment") }
    }
}
