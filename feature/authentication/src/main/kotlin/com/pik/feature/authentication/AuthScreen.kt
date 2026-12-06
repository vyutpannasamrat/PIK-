package com.pik.feature.authentication

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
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
import com.pik.core.designsystem.PikSecondaryButton
import com.pik.core.designsystem.PikStateContainer
import com.pik.core.designsystem.PikSurfaceCard
import com.pik.core.designsystem.PikTextField

@Composable
fun AuthScreen(
    onContinueToOnboarding: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: AuthViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(uiState) {
        val data = (uiState as? com.pik.core.designsystem.PikUiState.Success)?.data
        if (data?.readyForOnboarding == true) {
            onContinueToOnboarding()
        }
    }

    PikStateContainer(
        state = uiState,
        onRetry = { viewModel.navigateTo(AuthFlowStep.WELCOME) },
        modifier = modifier,
    ) { data ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            when (data.step) {
                AuthFlowStep.WELCOME -> WelcomeScreen(
                    onCreateAccount = { viewModel.navigateTo(AuthFlowStep.REGISTER) },
                    onSignIn = { viewModel.navigateTo(AuthFlowStep.LOGIN) },
                )

                AuthFlowStep.REGISTER -> RegistrationScreen(
                    onRegister = viewModel::register,
                    onBackToWelcome = { viewModel.navigateTo(AuthFlowStep.WELCOME) },
                )

                AuthFlowStep.LOGIN -> LoginScreen(
                    onLogin = viewModel::login,
                    onForgotPassword = { viewModel.navigateTo(AuthFlowStep.RECOVERY) },
                    onBackToWelcome = { viewModel.navigateTo(AuthFlowStep.WELCOME) },
                )

                AuthFlowStep.RECOVERY -> RecoveryScreen(
                    notice = data.recoveryNotice,
                    onRequestRecovery = viewModel::requestRecovery,
                    onBackToLogin = { viewModel.navigateTo(AuthFlowStep.LOGIN) },
                )

                AuthFlowStep.VERIFICATION -> VerificationScreen(
                    onStartAgeVerification = viewModel::startAgeVerification,
                    onProceedToConsent = { viewModel.navigateTo(AuthFlowStep.CONSENT) },
                    onLogout = viewModel::logout,
                )

                AuthFlowStep.VERIFICATION_PENDING -> VerificationPendingScreen(
                    notice = data.verification?.notice,
                    onRefreshStatus = viewModel::refreshVerificationStatus,
                    onContinueConsent = { viewModel.navigateTo(AuthFlowStep.CONSENT) },
                    onLogout = viewModel::logout,
                )

                AuthFlowStep.VERIFICATION_FAILED -> VerificationFailureScreen(
                    reason = data.verification?.failureReason,
                    onRetryVerification = viewModel::startAgeVerification,
                    onLogout = viewModel::logout,
                )

                AuthFlowStep.ACCOUNT_RESTRICTED -> AccountRestrictedScreen(
                    reason = data.restrictionReason,
                    onBackToWelcome = { viewModel.navigateTo(AuthFlowStep.WELCOME) },
                )

                AuthFlowStep.CONSENT -> ConsentScreen(
                    onAcceptConsents = viewModel::grantRequiredConsents,
                    onRequestDeletion = viewModel::initiateAccountDeletion,
                )
            }
        }
    }
}

@Composable
fun WelcomeScreen(
    onCreateAccount: () -> Unit,
    onSignIn: () -> Unit,
) {
    Text("Pik — Prema Ishq Kadal", style = MaterialTheme.typography.headlineMedium)
    Text(
        "Strictly 18+ human-connection platform for Friends, Dating, and Casual experiences. Zero AI chatbots.",
        style = MaterialTheme.typography.bodyMedium,
    )
    PikSurfaceCard {
        Text("Privacy & Safety First", style = MaterialTheme.typography.titleMedium)
        Text("Server-enforced 18+ age boundary, separated discovery modes, and human-operated support.")
    }
    PikPrimaryButton(
        text = "Create 18+ Account",
        onClick = onCreateAccount,
        modifier = Modifier.fillMaxWidth(),
    )
    PikSecondaryButton(
        text = "Sign In",
        onClick = onSignIn,
        modifier = Modifier.fillMaxWidth(),
    )
}

@Composable
fun RegistrationScreen(
    onRegister: (email: String, password: String, displayName: String, dob: String) -> Unit,
    onBackToWelcome: () -> Unit,
) {
    var displayName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var dob by remember { mutableStateOf("") }

    Text("Create Your Pik Account", style = MaterialTheme.typography.headlineSmall)
    PikTextField(value = displayName, onValueChange = { displayName = it }, label = "Display name")
    PikTextField(value = email, onValueChange = { email = it }, label = "Email address")
    PikTextField(value = password, onValueChange = { password = it }, label = "Password (8+ chars)")
    PikTextField(value = dob, onValueChange = { dob = it }, label = "Date of birth (YYYY-MM-DD)")
    PikPrimaryButton(
        text = "Register",
        onClick = { onRegister(email, password, displayName, dob) },
        modifier = Modifier.fillMaxWidth(),
    )
    TextButton(onClick = onBackToWelcome) { Text("Back") }
}

@Composable
fun LoginScreen(
    onLogin: (email: String, password: String) -> Unit,
    onForgotPassword: () -> Unit,
    onBackToWelcome: () -> Unit,
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Text("Sign In to Pik", style = MaterialTheme.typography.headlineSmall)
    PikTextField(value = email, onValueChange = { email = it }, label = "Email address")
    PikTextField(value = password, onValueChange = { password = it }, label = "Password")
    PikPrimaryButton(
        text = "Sign In",
        onClick = { onLogin(email, password) },
        modifier = Modifier.fillMaxWidth(),
    )
    TextButton(onClick = onForgotPassword) { Text("Recover Account Access") }
    TextButton(onClick = onBackToWelcome) { Text("Back") }
}

@Composable
fun RecoveryScreen(
    notice: String?,
    onRequestRecovery: (email: String) -> Unit,
    onBackToLogin: () -> Unit,
) {
    var email by remember { mutableStateOf("") }
    Text("Account Recovery", style = MaterialTheme.typography.headlineSmall)
    PikTextField(value = email, onValueChange = { email = it }, label = "Registered email address")
    if (!notice.isNullOrBlank()) {
        PikSurfaceCard { Text(notice, style = MaterialTheme.typography.bodyMedium) }
    }
    PikPrimaryButton(
        text = "Request Recovery",
        onClick = { onRequestRecovery(email) },
        modifier = Modifier.fillMaxWidth(),
    )
    TextButton(onClick = onBackToLogin) { Text("Back to Sign In") }
}

@Composable
fun VerificationScreen(
    onStartAgeVerification: () -> Unit,
    onProceedToConsent: () -> Unit,
    onLogout: () -> Unit,
) {
    Text("18+ Age Verification", style = MaterialTheme.typography.headlineSmall)
    PikSurfaceCard {
        Text(
            "Pik requires verified 18+ eligibility before Dating discovery or full social activation. " +
                "We never fabricate verification badges when a provider is unconfigured.",
            style = MaterialTheme.typography.bodyMedium,
        )
    }
    PikPrimaryButton(
        text = "Start 18+ Verification",
        onClick = onStartAgeVerification,
        modifier = Modifier.fillMaxWidth(),
    )
    PikSecondaryButton(
        text = "Review Privacy & Consent",
        onClick = onProceedToConsent,
        modifier = Modifier.fillMaxWidth(),
    )
    TextButton(onClick = onLogout) { Text("Sign Out") }
}

@Composable
fun VerificationPendingScreen(
    notice: String?,
    onRefreshStatus: () -> Unit,
    onContinueConsent: () -> Unit,
    onLogout: () -> Unit,
) {
    Text("Verification Pending", style = MaterialTheme.typography.headlineSmall)
    PikSurfaceCard {
        Text(
            notice ?: "Your verification check is pending server confirmation.",
            style = MaterialTheme.typography.bodyMedium,
        )
    }
    PikPrimaryButton(
        text = "Refresh Status",
        onClick = onRefreshStatus,
        modifier = Modifier.fillMaxWidth(),
    )
    PikSecondaryButton(
        text = "Continue to Consent Setup",
        onClick = onContinueConsent,
        modifier = Modifier.fillMaxWidth(),
    )
    TextButton(onClick = onLogout) { Text("Sign Out") }
}

@Composable
fun VerificationFailureScreen(
    reason: String?,
    onRetryVerification: () -> Unit,
    onLogout: () -> Unit,
) {
    Text("Verification Failed", style = MaterialTheme.typography.headlineSmall)
    PikSurfaceCard {
        Text(
            "Reason: ${reason ?: "Unable to verify submitted proof."}",
            style = MaterialTheme.typography.bodyMedium,
        )
    }
    PikPrimaryButton(
        text = "Retry Verification",
        onClick = onRetryVerification,
        modifier = Modifier.fillMaxWidth(),
    )
    TextButton(onClick = onLogout) { Text("Sign Out") }
}

@Composable
fun AccountRestrictedScreen(
    reason: String?,
    onBackToWelcome: () -> Unit,
) {
    Text("Account Restricted", style = MaterialTheme.typography.headlineSmall)
    PikSurfaceCard {
        Text(
            reason ?: "Your account is currently restricted or suspended. Contact human support for review.",
            style = MaterialTheme.typography.bodyMedium,
        )
    }
    PikSecondaryButton(
        text = "Return to Welcome",
        onClick = onBackToWelcome,
        modifier = Modifier.fillMaxWidth(),
    )
}

@Composable
fun ConsentScreen(
    onAcceptConsents: (terms: Boolean, privacy: Boolean) -> Unit,
    onRequestDeletion: () -> Unit,
) {
    var termsAccepted by remember { mutableStateOf(false) }
    var privacyAccepted by remember { mutableStateOf(false) }

    Text("Privacy Disclosures & Consent", style = MaterialTheme.typography.headlineSmall)
    PikSurfaceCard {
        Text("Policy Version: 2026-12-01 (DPDP Compliant)", style = MaterialTheme.typography.labelLarge)
        Text("You can withdraw optional consents anytime in Consent Centre.")
    }
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(checked = termsAccepted, onCheckedChange = { termsAccepted = it })
        Text("I accept the Pik Terms of Service (18+)", style = MaterialTheme.typography.bodySmall)
    }
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(checked = privacyAccepted, onCheckedChange = { privacyAccepted = it })
        Text("I accept the Privacy Policy & data processing notice", style = MaterialTheme.typography.bodySmall)
    }
    PikPrimaryButton(
        text = "Confirm & Continue to Onboarding",
        onClick = { onAcceptConsents(termsAccepted, privacyAccepted) },
        enabled = termsAccepted && privacyAccepted,
        modifier = Modifier.fillMaxWidth(),
    )
    TextButton(onClick = onRequestDeletion) { Text("Initiate Account Deletion") }
}
