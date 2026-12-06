package com.pik.feature.intelligence

import com.pik.domain.intelligence.AiModule
import com.pik.domain.safety.ConsentPreference
import com.pik.domain.safety.ConsentScope
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PikAiOrchestratorTest {
    private val orchestrator = PikAiOrchestrator()

    @Test
    fun `blocks conversation assistant without explicit consent and prompt`() {
        val noConsent = mapOf(ConsentScope.AI_CONVERSATION_ASSIST to ConsentPreference(ConsentScope.AI_CONVERSATION_ASSIST, false, "v1"))
        val blocked = orchestrator.route(AiModule.CONVERSATION_ASSISTANT, noConsent, explicitUserPrompted = true)
        assertTrue(blocked is AiOrchestrationResult.ConsentRequired)

        val granted = mapOf(ConsentScope.AI_CONVERSATION_ASSIST to ConsentPreference(ConsentScope.AI_CONVERSATION_ASSIST, true, "v1"))
        val silentAttempt = orchestrator.route(AiModule.CONVERSATION_ASSISTANT, granted, explicitUserPrompted = false)
        assertTrue(silentAttempt is AiOrchestrationResult.ConsentRequired)
    }

    @Test
    fun `message balance hint is shown only to the less-active participant`() {
        assertNull(orchestrator.buildPrivateMessageBalanceHint("u1", viewerSentCount = 10, otherSentCount = 5))
        assertTrue(orchestrator.buildPrivateMessageBalanceHint("u2", viewerSentCount = 5, otherSentCount = 10) != null)
    }
}
