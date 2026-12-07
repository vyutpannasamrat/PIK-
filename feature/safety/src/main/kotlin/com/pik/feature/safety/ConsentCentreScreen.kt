package com.pik.feature.safety

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.pik.core.designsystem.PikPrimaryButton
import com.pik.core.designsystem.PikStateContainer
import com.pik.core.designsystem.PikSurfaceCard
import com.pik.core.designsystem.PikTextField

@Composable
fun ConsentCentreScreen(
    viewModel: SafetyViewModel = hiltViewModel(),
    consentViewModel: ConsentViewModel = hiltViewModel(),
    modifier: Modifier = Modifier,
) {
    val consents by consentViewModel.consents.collectAsStateWithLifecycle()
    val consentNotice by consentViewModel.consentNotice.collectAsStateWithLifecycle()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var blockInput by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        viewModel.refreshBlocks()
    }

    Column(
        modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Consent & Safety Centre", style = MaterialTheme.typography.headlineSmall)
        Text("All sensitive permissions default OFF. Withdraw consent anytime.", style = MaterialTheme.typography.bodySmall)
        consentNotice?.let { msg ->
            Text(msg, style = MaterialTheme.typography.labelMedium)
        }
        consents.values.forEach { pref ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(pref.scope.name.replace('_', ' '), style = MaterialTheme.typography.bodyMedium)
                Switch(
                    checked = pref.granted,
                    onCheckedChange = { consentViewModel.setConsent(pref.scope, it) },
                )
            }
        }

        PikStateContainer(
            state = uiState,
            onRetry = { viewModel.refreshBlocks() },
        ) { data ->
            PikSurfaceCard {
                Text("Blocked Users & Essential Safety Controls", style = MaterialTheme.typography.titleMedium)
                data.statusMessage?.let { msg ->
                    Text(msg, style = MaterialTheme.typography.labelMedium)
                }
                PikTextField(value = blockInput, onValueChange = { blockInput = it }, label = "User ID to block")
                PikPrimaryButton(
                    text = "Block User",
                    onClick = {
                        if (blockInput.isNotBlank()) {
                            viewModel.blockUser(blockInput.trim())
                            blockInput = ""
                        }
                    },
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                )
                data.blockedUserIds.forEach { id ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(id)
                        TextButton(onClick = { viewModel.unblockUser(id) }) { Text("Unblock") }
                    }
                }
            }
        }
    }
}
