package com.pik.feature.intelligence

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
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
import com.pik.core.designsystem.PikStateContainer
import com.pik.core.designsystem.PikSurfaceCard

@Composable
fun RelationshipInsightsScreen(
    modifier: Modifier = Modifier,
    viewModel: RelationshipInsightsViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var consentGranted by remember { mutableStateOf(false) }

    LaunchedEffect(consentGranted) {
        viewModel.loadInsights(consentGranted = consentGranted, viewerSentCount = 2, otherSentCount = 5)
    }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Relationship Analytics (Non-AI)", style = MaterialTheme.typography.headlineSmall)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text("Grant ANALYTICS_INSIGHTS consent")
            Switch(checked = consentGranted, onCheckedChange = { consentGranted = it })
        }

        PikStateContainer(
            state = uiState,
            onRetry = { viewModel.loadInsights(consentGranted, 2, 5) },
        ) { summary ->
            PikSurfaceCard {
                Text("Deterministic Engine · AI Used: ${summary.aiUsed}", style = MaterialTheme.typography.titleMedium)
                summary.privateBalanceHint?.let { hint ->
                    Text(hint, style = MaterialTheme.typography.bodyMedium)
                }
                Text(summary.disclaimer, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
