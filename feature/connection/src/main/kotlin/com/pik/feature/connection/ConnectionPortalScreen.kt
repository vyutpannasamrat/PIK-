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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.pik.domain.connection.ConnectionRank
import com.pik.domain.connection.ConnectionState
import com.pik.domain.connection.ConnectionStatus

@Composable
fun ConnectionPortalScreen(modifier: Modifier = Modifier) {
    var state by remember {
        mutableStateOf(
            ConnectionState("conn-1", ConnectionRank.FRIEND, ConnectionStatus.ACTIVE, false, false),
        )
    }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Connection Portal", style = MaterialTheme.typography.headlineSmall)
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Stage: ${state.currentRank.name.replace('_', ' ')}", style = MaterialTheme.typography.titleMedium)
                Text("Material: ${state.currentRank.materialTier.name.replace('_', ' ')}", style = MaterialTheme.typography.bodySmall)
                Text("Status: ${state.status.name} · Discovery Paused: ${state.externalDiscoveryPaused}", style = MaterialTheme.typography.bodySmall)
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                enabled = state.status == ConnectionStatus.ACTIVE,
                onClick = {
                    state = ConnectionRankStateMachine.applyMutualRankChange(
                        state,
                        ConnectionRank.BEST_FRIEND,
                        bothConfirmed = true,
                    )
                },
            ) {
                Text("Mutual: Best Friend")
            }
            OutlinedButton(
                enabled = state.status == ConnectionStatus.ACTIVE,
                onClick = { state = ConnectionRankStateMachine.endConnectionToBreakupArchive(state) },
            ) {
                Text("Archive Breakup")
            }
        }
    }
}
