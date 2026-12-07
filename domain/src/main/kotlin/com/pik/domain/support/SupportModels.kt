package com.pik.domain.support

data class SupportTicketItem(
    val id: String,
    val ticketNumber: String,
    val categorySlug: String,
    val categoryName: String,
    val subject: String,
    val status: String,
    val priority: String,
    val createdAt: String,
)

interface SupportRepository {
    suspend fun listTickets(): Result<List<SupportTicketItem>>
    suspend fun createTicket(
        categorySlug: String,
        subject: String,
        description: String,
    ): Result<SupportTicketItem>
}
