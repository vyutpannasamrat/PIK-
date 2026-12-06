package com.pik.feature.safety

import org.junit.Assert.assertEquals
import org.junit.Test

class ModerationAppealStateMachineTest {
    @Test
    fun `consequential suspension requires human reviewer and supports appeal`() {
        val openCase = ModerationCase("m1", ModerationStatus.OPEN)
        val autoAttempt = ModerationAppealStateMachine.applyDecision(openCase, ModerationDecision.SUSPENDED, isHumanReviewer = false)
        assertEquals(ModerationStatus.IN_REVIEW, autoAttempt.status)

        val humanDecided = ModerationAppealStateMachine.applyDecision(autoAttempt, ModerationDecision.SUSPENDED, isHumanReviewer = true)
        assertEquals(ModerationStatus.DECIDED, humanDecided.status)

        val appealed = ModerationAppealStateMachine.submitAppeal(humanDecided, "Account was compromised, now secured.")
        assertEquals(ModerationStatus.APPEALED, appealed.status)
    }
}
