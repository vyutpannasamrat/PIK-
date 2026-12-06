package com.pik.feature.intelligence

import com.pik.domain.intelligence.AnalyticsModule
import com.pik.domain.safety.ConsentPreference
import com.pik.domain.safety.ConsentScope
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class RelationshipAnalyticsEngineTest {
    private val engine = RelationshipAnalyticsEngine()

    @Test
    fun `blocks connection insights without explicit analytics consent`() {
        val noConsent = mapOf(ConsentScope.ANALYTICS_INSIGHTS to ConsentPreference(ConsentScope.ANALYTICS_INSIGHTS, false, "v1"))
        val blocked = engine.route(AnalyticsModule.CONNECTION_INSIGHTS, noConsent)
        assertEquals(AnalyticsRoutingResult.ConsentRequired(ConsentScope.ANALYTICS_INSIGHTS), blocked)

        val granted = mapOf(ConsentScope.ANALYTICS_INSIGHTS to ConsentPreference(ConsentScope.ANALYTICS_INSIGHTS, true, "v1"))
        val allowed = engine.route(AnalyticsModule.CONNECTION_INSIGHTS, granted)
        assertTrue(allowed is AnalyticsRoutingResult.Routed)
    }

    @Test
    fun `shows private message balance hint only to less active participant`() {
        assertNull(engine.buildPrivateMessageBalanceHint("u1", viewerSentCount = 12, otherSentCount = 8))
        val hint = engine.buildPrivateMessageBalanceHint("u1", viewerSentCount = 4, otherSentCount = 10)
        assertTrue(hint?.contains("4 messages sent") == true)
    }
}
