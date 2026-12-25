package com.pik.feature.gifts

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.pik.core.designsystem.PikPrimaryButton
import com.pik.core.designsystem.PikStateContainer
import com.pik.core.designsystem.PikSurfaceCard
import com.pik.core.designsystem.PikTextField

@Composable
fun GiftsScreen(
    modifier: Modifier = Modifier,
    viewModel: GiftsViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var recipient by remember { mutableStateOf("") }
    var giftTitle by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        viewModel.loadGifts("BIRTHDAY")
    }

    PikStateContainer(state = uiState, onRetry = { viewModel.loadGifts() }, modifier = modifier) { data ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Text("Gift Memory & Suggestions", style = MaterialTheme.typography.headlineSmall)
                Text("Gifts are tracked separately and NEVER counted as debt.", style = MaterialTheme.typography.bodySmall)
                data.statusMessage?.let { msg ->
                    Text(msg, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                }
            }

            item {
                PikSurfaceCard {
                    Text("Record a Gift", style = MaterialTheme.typography.titleMedium)
                    PikTextField(value = recipient, onValueChange = { recipient = it }, label = "Recipient user ID")
                    PikTextField(value = giftTitle, onValueChange = { giftTitle = it }, label = "Gift title")
                    PikPrimaryButton(
                        text = "Save Gift",
                        onClick = {
                            viewModel.recordGift(recipient, data.occasion, giftTitle)
                            giftTitle = ""
                        },
                        modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                    )
                }
            }

            if (data.suggestions.isNotEmpty()) {
                item {
                    PikSurfaceCard {
                        Text("Deterministic Ideas (${data.occasion})", style = MaterialTheme.typography.titleSmall)
                        data.suggestions.forEach { idea -> Text("• $idea", style = MaterialTheme.typography.bodySmall) }
                    }
                }
            }

            items(data.gifts, key = { it.id }) { gift ->
                PikSurfaceCard {
                    Text(gift.title, style = MaterialTheme.typography.titleSmall)
                    Text("To: ${gift.receiverId} · ${gift.occasion ?: "General"}", style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}
