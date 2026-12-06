package com.pik.feature.settings

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DsarAccountLifecycleCoordinatorTest {
    @Test
    fun `uses non-identifying tombstone and pseudonymises active financial ledger`() {
        val plan = DsarAccountLifecycleCoordinator.buildDeletionPlan(hasFinancialLedgerRecords = true)
        assertTrue(plan.revokeAllSessions)
        assertTrue(plan.purgePrivateProfileAndAnswers)
        assertEquals("Deleted Account", plan.sharedMemoryReplacementLabel)
        assertEquals(FinancialRetentionAction.PSEUDONYMISE_IMMUTABLE_LEDGER, plan.financialLedgerAction)
    }
}
