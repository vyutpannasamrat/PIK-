package com.pik.data.system

import com.pik.core.network.PikApiService
import javax.inject.Inject
import javax.inject.Singleton

data class SystemHealthSnapshot(
    val status: String,
    val service: String,
    val version: String,
    val healthy: Boolean,
    val persistenceMode: String,
    val redisConfigured: Boolean,
)

interface SystemHealthRepository {
    suspend fun fetchHealth(): Result<SystemHealthSnapshot>
}

@Singleton
class DefaultSystemHealthRepository @Inject constructor(
    private val apiService: PikApiService,
) : SystemHealthRepository {
    override suspend fun fetchHealth(): Result<SystemHealthSnapshot> = runCatching {
        val dto = apiService.getHealth().data
        SystemHealthSnapshot(
            status = dto.status,
            service = dto.service,
            version = dto.version,
            healthy = dto.healthy,
            persistenceMode = dto.persistenceMode,
            redisConfigured = dto.redisConfigured,
        )
    }
}
