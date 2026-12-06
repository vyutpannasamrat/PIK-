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

enum class AiModule {
    PROFILE_INTELLIGENCE,
    COMPATIBILITY,
    CONVERSATION_ASSISTANT,
    LOCAL_DISCOVERY,
    GIFT_INTELLIGENCE,
    CONNECTION_INSIGHTS,
    PERSONAL_GROWTH,
    SAFETY_ASSISTANCE,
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
