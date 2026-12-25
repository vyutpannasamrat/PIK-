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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
    var connectionId by remember { mutableStateOf("") }
    var selfUserId by remember { mutableStateOf("") }
    var partnerUserId by remember { mutableStateOf("") }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Connection Portal", style = MaterialTheme.typography.headlineSmall)
        PikStateContainer(
            state = uiState,
            onRetry = {
                if (connectionId.isNotBlank() && selfUserId.isNotBlank() && partnerUserId.isNotBlank()) {
                    viewModel.requestRankTransition(
                        userA = selfUserId.trim(),
                        userB = partnerUserId.trim(),
                        targetRank = ConnectionRank.BEST_FRIEND,
                        bothConfirmed = false,
                        connectionId = connectionId.trim(),
                    )
                }
            },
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
            OutlinedTextField(
                value = connectionId,
                onValueChange = { connectionId = it },
                label = { Text("Connection ID") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
            )
            OutlinedTextField(
                value = selfUserId,
                onValueChange = { selfUserId = it },
                label = { Text("Your User ID") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
            )
            OutlinedTextField(
                value = partnerUserId,
                onValueChange = { partnerUserId = it },
                label = { Text("Partner User ID") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    enabled = state.status == ConnectionStatus.ACTIVE && connectionId.isNotBlank() && selfUserId.isNotBlank() && partnerUserId.isNotBlank(),
                    onClick = {
                        viewModel.requestRankTransition(
                            userA = selfUserId.trim(),
                            userB = partnerUserId.trim(),
                            targetRank = ConnectionRank.BEST_FRIEND,
                            bothConfirmed = false,
                            connectionId = connectionId.trim(),
                        )
                    },
                ) {
                    Text("Propose: Best Friend")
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
