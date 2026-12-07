package com.pik.feature.connection

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.pik.core.designsystem.PikStateContainer
import com.pik.domain.connection.ConnectionRank
import com.pik.domain.connection.ConnectionStatus

@Composable
fun ConnectionPortalScreen(
    viewModel: ConnectionPortalViewModel = hiltViewModel(),
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Connection Portal", style = MaterialTheme.typography.headlineSmall)
        PikStateContainer(
            state = uiState,
            onRetry = {},
        ) { data ->
            val state = data.state
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Stage: ${state.currentRank.name.replace('_', ' ')}", style = MaterialTheme.typography.titleMedium)
                    Text("Material: ${state.currentRank.materialTier.name.replace('_', ' ')}", style = MaterialTheme.typography.bodySmall)
                    Text("Status: ${state.status.name} · Discovery Paused: ${state.externalDiscoveryPaused}", style = MaterialTheme.typography.bodySmall)
                    data.statusMessage?.let { msg ->
                        Text(msg, style = MaterialTheme.typography.labelMedium)
                    }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    enabled = state.status == ConnectionStatus.ACTIVE,
                    onClick = {
                        viewModel.requestRankTransition(
                            userA = "me",
                            userB = "partner",
                            targetRank = ConnectionRank.BEST_FRIEND,
                            bothConfirmed = true,
                        )
                    },
                ) {
                    Text("Mutual: Best Friend")
                }
                OutlinedButton(
                    enabled = state.status == ConnectionStatus.ACTIVE,
                    onClick = { viewModel.archiveBreakup() },
                ) {
                    Text("Archive Breakup")
                }
            }
        }
    }
}
