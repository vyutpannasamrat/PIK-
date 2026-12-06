package com.pik.feature.authentication

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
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
import com.pik.domain.auth.AuthMethod

@Composable
fun AuthScreen(
    onContinueToOnboarding: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: AuthViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var input by remember { mutableStateOf("") }

    PikStateContainer(
        state = uiState,
        onRetry = { viewModel.requestOtp(input) },
        modifier = modifier,
    ) { data ->
        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text("Welcome to Pik", style = MaterialTheme.typography.headlineMedium)
            Text(
                "Strictly 18+ human-connection platform. Your privacy is the default.",
                style = MaterialTheme.typography.bodyMedium,
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(AuthMethod.PHONE_OTP to "Phone", AuthMethod.EMAIL_PASSWORD to "Email", AuthMethod.PASSKEY_FIDO2 to "Passkey")
                    .forEach { (method, label) ->
                        FilterChip(
                            selected = data.selectedMethod == method,
                            onClick = { viewModel.selectMethod(method) },
                            label = { Text(label) },
                        )
                    }
            }

            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                label = { Text("Phone number or email") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )

            Button(
                onClick = { viewModel.requestOtp(input) },
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Continue")
            }

            Spacer(Modifier.height(8.dp))
            Button(
                onClick = onContinueToOnboarding,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Preview 18+ Onboarding")
            }
        }
    }
}
