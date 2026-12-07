package com.pik.core.designsystem

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Mandatory 6-State UI Contract (ADR-020 / Micro-Feature Registry):
 * Every interactive screen in Pik handles Loading, Success, Empty, Error, Offline, and Disabled.
 */
sealed interface PikUiState<out T> {
    data object Loading : PikUiState<Nothing>
    data class Success<T>(val data: T) : PikUiState<T>
    data class Empty(val title: String, val hint: String) : PikUiState<Nothing>
    data class Error(val message: String) : PikUiState<Nothing>
    data class Offline(val cachedHint: String = "You're offline. Changes will sync when reconnected.") : PikUiState<Nothing>
    data class Disabled(val reason: String) : PikUiState<Nothing>
}

@Composable
fun <T> PikStateContainer(
    state: PikUiState<T>,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable (T) -> Unit,
) {
    val reduceMotion = rememberReduceMotion()
    AnimatedContent(
        targetState = state,
        transitionSpec = { PikMotion.stateContentTransform(reduceMotion) },
        contentKey = { it::class },
        label = "PikStateContainer",
        modifier = modifier,
    ) { target ->
        when (target) {
            is PikUiState.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            is PikUiState.Success -> content(target.data)
            is PikUiState.Empty -> CenteredMessage(target.title, target.hint)
            is PikUiState.Error -> CenteredMessage("Something went wrong", target.message, onRetry)
            is PikUiState.Offline -> CenteredMessage("Offline", target.cachedHint, onRetry)
            is PikUiState.Disabled -> CenteredMessage("Unavailable", target.reason)
        }
    }
}

@Composable
private fun CenteredMessage(
    title: String,
    body: String,
    onRetry: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(text = title, style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = body, style = MaterialTheme.typography.bodyMedium)
        if (onRetry != null) {
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = onRetry) { Text("Retry") }
        }
    }
}
