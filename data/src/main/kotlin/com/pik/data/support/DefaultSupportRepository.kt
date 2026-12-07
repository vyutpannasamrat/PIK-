package com.pik.data.support

import com.pik.core.network.CreateSupportTicketRequestDto
import com.pik.core.network.PikApiService
import com.pik.core.network.SupportTicketDto
import com.pik.domain.support.SupportRepository
import com.pik.domain.support.SupportTicketItem
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DefaultSupportRepository @Inject constructor(
    private val apiService: PikApiService,
) : SupportRepository {

    override suspend fun listTickets(): Result<List<SupportTicketItem>> = runCatching {
        apiService.getSupportTickets().data.tickets.map { it.toDomain() }
    }

    override suspend fun createTicket(
        categorySlug: String,
        subject: String,
        description: String,
    ): Result<SupportTicketItem> = runCatching {
        apiService.createSupportTicket(
            CreateSupportTicketRequestDto(
                categorySlug = categorySlug,
                subject = subject,
                description = description,
            ),
        ).data.toDomain()
    }

    private fun SupportTicketDto.toDomain(): SupportTicketItem = SupportTicketItem(
        id = id,
        ticketNumber = ticketNumber,
        categorySlug = categorySlug,
        categoryName = categoryName,
        subject = subject,
        status = status,
        priority = priority,
        createdAt = createdAt,
    )
}
