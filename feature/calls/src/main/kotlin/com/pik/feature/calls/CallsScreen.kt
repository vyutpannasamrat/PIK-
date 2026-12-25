package com.pik.feature.calls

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

@Composable
fun CallsScreen(
    viewModel: CallsViewModel = hiltViewModel(),
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var calleeId by remember { mutableStateOf("") }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Audio & Video Calls (WebRTC)", style = MaterialTheme.typography.headlineSmall)
        PikStateContainer(state = uiState, onRetry = { viewModel.endCall() }) { data ->
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Signalling State: ${data.callState.name}", style = MaterialTheme.typography.titleMedium)
                        Text(data.statusNotice, style = MaterialTheme.typography.bodySmall)
                    }
                }
                OutlinedTextField(
                    value = calleeId,
                    onValueChange = { calleeId = it },
                    label = { Text("Connection User ID") },
                    modifier = Modifier.fillMaxWidth(),
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        enabled = data.callsAvailable && calleeId.isNotBlank(),
                        onClick = { viewModel.startCall(calleeId.trim(), videoEnabled = false) },
                    ) {
                        Text("Audio Call")
                    }
                    OutlinedButton(
                        enabled = data.callsAvailable && calleeId.isNotBlank(),
                        onClick = { viewModel.startCall(calleeId.trim(), videoEnabled = true) },
                    ) {
                        Text("Video Call")
                    }
                }
            }
        }
    }
}
