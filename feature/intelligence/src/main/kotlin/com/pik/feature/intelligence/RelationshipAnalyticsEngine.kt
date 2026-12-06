package com.pik.feature.intelligence

import com.pik.domain.intelligence.AnalyticsModule
import com.pik.domain.safety.ConsentPreference
import com.pik.domain.safety.ConsentScope

sealed interface AnalyticsRoutingResult {
    data class Routed(val module: AnalyticsModule, val contextSummary: String) : AnalyticsRoutingResult
    data class ConsentRequired(val missingScope: ConsentScope) : AnalyticsRoutingResult
}

/**
 * Deterministic Relationship Analytics Engine (F-14 / ADR-039).
 * Preserves the non-AI Analysis component: enforces explicit consent before running
 * Connection Insights, never scans E2EE chats, never uses LLMs/chatbots, and never exposes message balance publicly.
 */
class RelationshipAnalyticsEngine {

    fun route(
        module: AnalyticsModule,
        consents: Map<ConsentScope, ConsentPreference>,
    ): AnalyticsRoutingResult {
        val requiredScope = when (module) {
            AnalyticsModule.CONNECTION_INSIGHTS -> ConsentScope.ANALYTICS_INSIGHTS
            else -> null
        }

        if (requiredScope != null && consents[requiredScope]?.granted != true) {
            return AnalyticsRoutingResult.ConsentRequired(requiredScope)
        }

        return AnalyticsRoutingResult.Routed(
            module = module,
            contextSummary = "Deterministic analytics consent verified for ${module.name}",
        )
    }

    /**
     * Message balance insights are shown privately ONLY to the less-active participant (AGENTS.md Section 6).
     */
    fun buildPrivateMessageBalanceHint(
        viewerId: String,
        viewerSentCount: Int,
        otherSentCount: Int,
    ): String? {
        if (viewerSentCount >= otherSentCount || otherSentCount <= 0) return null
        return "Observation ($viewerId): $viewerSentCount messages sent compared to $otherSentCount received."
    }
}
