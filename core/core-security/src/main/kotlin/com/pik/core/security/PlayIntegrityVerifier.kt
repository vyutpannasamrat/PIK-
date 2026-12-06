package com.pik.core.security

import android.content.Context
import com.google.android.play.core.integrity.IntegrityManagerFactory
import com.google.android.play.core.integrity.IntegrityTokenRequest
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.suspendCancellableCoroutine
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.coroutines.resume

interface PlayIntegrityVerifier {
    suspend fun requestIntegrityToken(nonce: String, cloudProjectNumber: Long?): Result<String>
}

/**
 * Google Play Integrity API adapter (SEC-10 / REM-014).
 * Fails closed with IllegalStateException when cloudProjectNumber is not provisioned (BLOCKED).
 */
@Singleton
class GooglePlayIntegrityVerifier @Inject constructor(
    @ApplicationContext private val context: Context,
) : PlayIntegrityVerifier {
    override suspend fun requestIntegrityToken(nonce: String, cloudProjectNumber: Long?): Result<String> {
        if (cloudProjectNumber == null || cloudProjectNumber <= 0L) {
            return Result.failure(
                IllegalStateException("BLOCKED: Google Cloud project number not provisioned for Play Integrity."),
            )
        }
        val manager = IntegrityManagerFactory.create(context)
        val request = IntegrityTokenRequest.builder()
            .setNonce(nonce)
            .setCloudProjectNumber(cloudProjectNumber)
            .build()

        return suspendCancellableCoroutine { cont ->
            manager.requestIntegrityToken(request)
                .addOnSuccessListener { response ->
                    if (cont.isActive) cont.resume(Result.success(response.token()))
                }
                .addOnFailureListener { error ->
                    if (cont.isActive) cont.resume(Result.failure(error))
                }
        }
    }
}
