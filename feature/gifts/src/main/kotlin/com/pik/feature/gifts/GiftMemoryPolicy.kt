package com.pik.feature.gifts

/**
 * Enforces AGENTS.md Section 6: Gifts are recorded as GiftMemory and NEVER counted as debt.
 */
data class GiftMemoryRecord(
    val giftId: String,
    val senderId: String,
    val recipientId: String,
    val title: String,
    val countsTowardDebt: Boolean = false,
)

object GiftMemoryPolicy {
    fun createGiftMemory(giftId: String, senderId: String, recipientId: String, title: String): GiftMemoryRecord {
        require(senderId != recipientId) { "Sender and recipient must differ" }
        require(title.isNotBlank()) { "Gift memory title required" }
        return GiftMemoryRecord(
            giftId = giftId,
            senderId = senderId,
            recipientId = recipientId,
            title = title.trim(),
            countsTowardDebt = false,
        )
    }
}
