package com.pik.feature.settings

/**
 * Implements GAP-PROD-006 / PIK-DAT-001 (DSAR Export & Cascading Deletion Rules).
 */
data class AccountDeletionPlan(
    val revokeAllSessions: Boolean,
    val purgePrivateProfileAndAnswers: Boolean,
    val sharedMemoryReplacementLabel: String,
    val financialLedgerAction: FinancialRetentionAction,
)

enum class FinancialRetentionAction {
    PSEUDONYMISE_IMMUTABLE_LEDGER,
    ERASE_NO_ACTIVE_RECORDS,
}

object DsarAccountLifecycleCoordinator {
    fun buildDeletionPlan(hasFinancialLedgerRecords: Boolean): AccountDeletionPlan {
        return AccountDeletionPlan(
            revokeAllSessions = true,
            purgePrivateProfileAndAnswers = true,
            sharedMemoryReplacementLabel = "Deleted Account",
            financialLedgerAction = if (hasFinancialLedgerRecords) {
                FinancialRetentionAction.PSEUDONYMISE_IMMUTABLE_LEDGER
            } else {
                FinancialRetentionAction.ERASE_NO_ACTIVE_RECORDS
            },
        )
    }
}
