package com.pik.data.eligibility

import com.pik.core.network.EvaluateEligibilityRequestDto
import com.pik.core.network.PikApiService
import com.pik.domain.discovery.ConnectionMode
import com.pik.domain.eligibility.EligibilityDecision
import com.pik.domain.eligibility.EligibilityRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DefaultEligibilityRepository @Inject constructor(
    private val apiService: PikApiService,
) : EligibilityRepository {
    override suspend fun evaluateServerEligibility(
        featureKey: String,
        activeMode: ConnectionMode,
    ): Result<EligibilityDecision> = runCatching {
        val dto = apiService.evaluateEligibility(
            EvaluateEligibilityRequestDto(featureKey = featureKey, activeMode = activeMode.name),
        ).data
        EligibilityDecision(
            allowed = dto.allowed,
            reasonCode = dto.reasonCode,
            usedInternalOverride = dto.usedInternalOverride,
        )
    }
}
