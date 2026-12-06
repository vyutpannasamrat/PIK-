package com.pik.feature.recommendations

/**
 * Complete inventory of all 10 Experience Ecosystem concepts (F-19) and 6 Celebrations sections (F-18 / Module Y).
 */
enum class ExperienceEcosystemType(val entertainmentOnly: Boolean) {
    PARALLEL_UNIVERSE(entertainmentOnly = true),
    MYSTERY_MISSIONS(entertainmentOnly = false),
    TIME_CAPSULE(entertainmentOnly = false),
    DATE_ROULETTE(entertainmentOnly = false),
    HUMAN_BINGO(entertainmentOnly = false),
    DREAM_BOARD(entertainmentOnly = false),
    PERSONALITY_ARCADE(entertainmentOnly = true),
    CITY_SECRETS(entertainmentOnly = false),
    ALTERNATE_REALITY_CALENDAR(entertainmentOnly = false),
    THE_HUMAN_MUSEUM(entertainmentOnly = false),
}

enum class CelebrationSection {
    FESTIVAL_UNIVERSE,
    VIBE_AND_BELIEF_PROFILE,
    FESTIVE_STYLE_STUDIO,
    FESTIVAL_TRAVEL,
    DATE_AND_ACTIVITY_STUDIO,
    SHARED_MEMORIES_AND_GOALS,
}
