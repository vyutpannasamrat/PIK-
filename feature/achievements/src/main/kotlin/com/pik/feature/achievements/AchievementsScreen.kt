package com.pik.feature.achievements

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.pik.core.designsystem.PikStateContainer

@Composable
fun AchievementsScreen(
    viewModel: AchievementsViewModel = hiltViewModel(),
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.loadAchievements()
    }

    PikStateContainer(
        state = uiState,
        onRetry = { viewModel.loadAchievements() },
        modifier = modifier,
    ) { data ->
        val earnedCodes = data.earnedBadges.map { it.code }.toSet()
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Text("Milestones & Achievements", style = MaterialTheme.typography.headlineSmall)
                Text(
                    "Unlocked milestones reflect verified real actions without manipulative streak pressure.",
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
            items(PikMilestone.entries, key = { it.name }) { milestone ->
                val earned = milestone.name in earnedCodes
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(milestone.title, style = MaterialTheme.typography.titleMedium)
                        Text(
                            if (earned) "Status: Earned" else "Status: Locked",
                            style = MaterialTheme.typography.bodySmall,
                        )
                    }
                }
            }
        }
    }
}
