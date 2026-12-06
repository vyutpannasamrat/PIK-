package com.pik.data.notifications

import com.pik.core.network.PikApiService
import com.pik.core.network.RegisterDeviceRequestDto
import com.pik.core.notifications.FcmTokenRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DefaultFcmTokenRepository @Inject constructor(
    private val apiService: PikApiService,
) : FcmTokenRepository {
    override suspend fun registerToken(token: String): Result<Unit> = runCatching {
        apiService.registerPushDevice(RegisterDeviceRequestDto(deviceToken = token))
    }

    override suspend fun deleteTokenOnLogout(): Result<Unit> = runCatching {
        apiService.revokePushDevice(emptyMap())
    }
}
