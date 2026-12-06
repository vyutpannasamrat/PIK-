package com.pik.feature.intelligence

import com.pik.domain.intelligence.AiModule
import com.pik.domain.safety.ConsentPreference
import com.pik.domain.safety.ConsentScope

sealed interface AiOrchestrationResult {
    data class Routed(val module: AiModule, val contextSummary: String) : AiOrchestrationResult
    data class ConsentRequired(val missingScope: ConsentScope) : AiOrchestrationResult
}

/**
 * Pik AI Orchestrator (F-14 / AGENTS.md Section 6 / ADR-018).
 * Enforces explicit consent before routing to intelligence modules;
 * never scans E2EE chats silently, never diagnoses, and never exposes message balance publicly.
 */
class PikAiOrchestrator {

    fun route(
        module: AiModule,
        consents: Map<ConsentScope, ConsentPreference>,
        explicitUserPrompted: Boolean,
    ): AiOrchestrationResult {
        val requiredScope = when (module) {
            AiModule.CONVERSATION_ASSISTANT -> ConsentScope.AI_CONVERSATION_ASSIST
            AiModule.CONNECTION_INSIGHTS -> ConsentScope.ANALYTICS_INSIGHTS
            else -> null
        }

        if (requiredScope != null && consents[requiredScope]?.granted != true) {
            return AiOrchestrationResult.ConsentRequired(requiredScope)
        }
        if (module == AiModule.CONVERSATION_ASSISTANT && !explicitUserPrompted) {
            return AiOrchestrationResult.ConsentRequired(ConsentScope.AI_CONVERSATION_ASSIST)
        }

        return AiOrchestrationResult.Routed(
            module = module,
            contextSummary = "Consent verified for ${module.name}",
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
