package com.pik.feature.stories

data class StoryItem(
    val id: String,
    val authorId: String,
    val mediaUrl: String,
    val expiresAtEpochMs: Long,
)

object StoryExpirationEvaluator {
    fun filterActive(stories: List<StoryItem>, nowEpochMs: Long): List<StoryItem> =
        stories.filter { it.expiresAtEpochMs > nowEpochMs }
}
