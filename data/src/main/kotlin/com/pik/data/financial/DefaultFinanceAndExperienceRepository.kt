package com.pik.data.financial

import com.pik.core.network.CelebrationOverlapRequestDto
import com.pik.core.network.ConfirmSettlementRequestDto
import com.pik.core.network.CreateExpenseRequestDto
import com.pik.core.network.CreateProposalRequestDto
import com.pik.core.network.ExpenseDto
import com.pik.core.network.ExpenseShareDto
import com.pik.core.network.PikApiService
import com.pik.core.network.RecordGiftRequestDto
import com.pik.core.network.RespondProposalRequestDto
import com.pik.domain.financial.DuoExpenseRepository
import com.pik.domain.financial.ExpenseRecord
import com.pik.domain.financial.ExpenseShare
import com.pik.domain.financial.ExperienceProposal
import com.pik.domain.financial.ExperienceRepository
import com.pik.domain.financial.GiftRecord
import com.pik.domain.financial.GiftsBundle
import java.math.BigDecimal
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DefaultDuoExpenseRepository @Inject constructor(
    private val apiService: PikApiService,
) : DuoExpenseRepository {

    override suspend fun createExpense(
        connectionId: String,
        title: String,
        totalAmount: BigDecimal,
        shares: List<ExpenseShare>,
        idempotencyKey: String,
    ): Result<ExpenseRecord> = runCatching {
        apiService.createExpense(
            CreateExpenseRequestDto(
                connectionId = connectionId,
                title = title,
                totalAmount = totalAmount.toPlainString(),
                shares = shares.map { ExpenseShareDto(it.participantId, it.shareAmount.toPlainString(), it.isSettled) },
                idempotencyKey = idempotencyKey,
            ),
        ).data.toDomain()
    }

    override suspend fun listExpenses(connectionId: String): Result<Pair<BigDecimal, List<ExpenseRecord>>> = runCatching {
        val dto = apiService.listExpenses(connectionId).data
        BigDecimal(dto.netAgreedBalance) to dto.expenses.map { it.toDomain() }
    }

    override suspend fun confirmSettlement(connectionId: String): Result<BigDecimal> = runCatching {
        val dto = apiService.confirmSettlement(ConfirmSettlementRequestDto(connectionId)).data
        BigDecimal(dto.settledNetBalance)
    }

    private fun ExpenseDto.toDomain(): ExpenseRecord = ExpenseRecord(
        id = id,
        connectionId = connectionId,
        payerId = payerId,
        totalAmount = BigDecimal(totalAmount),
        currencyCode = currency,
        category = title,
        mutualAgreementConfirmed = mutualAgreementConfirmed,
        shares = shares.map { ExpenseShare(it.participantId, BigDecimal(it.shareAmount), it.isSettled) },
    )
}

@Singleton
class DefaultExperienceRepository @Inject constructor(
    private val apiService: PikApiService,
) : ExperienceRepository {

    override suspend fun listProposals(): Result<List<ExperienceProposal>> = runCatching {
        apiService.listProposals().data.proposals.map { dto ->
            ExperienceProposal(dto.id, dto.title, dto.category, dto.partnerUserId, dto.status)
        }
    }

    override suspend fun createProposal(
        title: String,
        category: String,
        partnerUserId: String,
    ): Result<ExperienceProposal> = runCatching {
        val dto = apiService.createProposal(CreateProposalRequestDto(title, category, partnerUserId)).data
        ExperienceProposal(dto.id, dto.title, dto.category, dto.partnerUserId, dto.status)
    }

    override suspend fun respondProposal(proposalId: String, confirm: Boolean): Result<ExperienceProposal> = runCatching {
        val dto = apiService.respondProposal(
            RespondProposalRequestDto(proposalId, if (confirm) "CONFIRM" else "CANCEL"),
        ).data
        ExperienceProposal(dto.id, dto.title, dto.category, dto.partnerUserId, dto.status)
    }

    override suspend fun computeCelebrationOverlap(prefsA: List<String>, prefsB: List<String>): Result<Double> =
        runCatching {
            apiService.computeCelebrationOverlap(CelebrationOverlapRequestDto(prefsA, prefsB)).data.overlapScore
        }

    override suspend fun recordGift(recipientUserId: String, occasion: String, title: String): Result<GiftRecord> =
        runCatching {
            val dto = apiService.recordGift(RecordGiftRequestDto(recipientUserId, occasion, title)).data
            GiftRecord(dto.id, "", dto.giverUserId, dto.recipientUserId, dto.title, null, dto.occasion)
        }

    override suspend fun listGifts(occasion: String): Result<GiftsBundle> = runCatching {
        val dto = apiService.listGifts(occasion).data
        GiftsBundle(
            gifts = dto.gifts.map { GiftRecord(it.id, "", it.giverUserId, it.recipientUserId, it.title, null, it.occasion) },
            suggestions = dto.suggestions,
        )
    }
}
