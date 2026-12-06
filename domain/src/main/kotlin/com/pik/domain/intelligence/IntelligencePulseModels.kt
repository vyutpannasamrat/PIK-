package com.pik.domain.intelligence

enum class PulseSurface {
    DISCOVER,
    FEED,
    REELS,
    STORIES,
    TRENDS,
    MATCH,
    CHAT_IQ,
    EXPLORE,
    CONNECTION,
    GROW,
}

/**
 * Deterministic, non-AI Relationship Analytics & Discovery modules (F-14 / ADR-039).
 * AI chatbots and conversational assistants are permanently excluded.
 */
enum class AnalyticsModule {
    PROFILE_ANALYTICS,
    COMPATIBILITY,
    LOCAL_DISCOVERY,
    GIFT_MEMORY,
    CONNECTION_INSIGHTS,
    PERSONAL_GROWTH,
    SAFETY_RULES,
}

data class PulseCandidate(
    val id: String,
    val authorOrOwnerId: String,
    val baseRelevance: Double,
    val impressionCount: Int,
    val reasonLabel: String,
    val passesSafetyAndIntentFilter: Boolean,
)

data class RankedPulseItem(
    val id: String,
    val finalScore: Double,
    val whyThis: String,
)
