package com.pik.core.network

import com.pik.core.security.SecureTokenStore
import com.pik.core.security.StoredSessionTokens
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Provides the active bearer token for authenticated Pik API requests.
 */
fun interface AuthTokenProvider {
    fun currentAccessToken(): String?
}

/**
 * Mutable session token holder used by repositories to update/clear bearer credentials.
 */
interface MutableAuthTokenProvider : AuthTokenProvider {
    suspend fun persistSessionTokens(accessToken: String, refreshToken: String, tokenFamilyId: String)
    suspend fun clearSessionTokens()
}

/**
 * Default in-memory provider for unit tests without Android Context / Keystore.
 */
@Singleton
class InMemoryAuthTokenProvider @Inject constructor() : MutableAuthTokenProvider {
    @Volatile
    private var token: String? = null

    fun setToken(accessToken: String?) {
        token = accessToken?.takeIf { it.isNotBlank() }
    }

    override suspend fun persistSessionTokens(accessToken: String, refreshToken: String, tokenFamilyId: String) {
        setToken(accessToken)
    }

    override suspend fun clearSessionTokens() {
        token = null
    }

    override fun currentAccessToken(): String? = token
}

/**
 * Keystore-backed persistent AuthTokenProvider (SEC-02 / REM-003).
 * Hydrates an in-memory volatile cache from SecureTokenStore so OkHttp interceptors
 * read the bearer token without blocking while persisting across process restarts.
 */
@Singleton
class PersistentAuthTokenProvider @Inject constructor(
    private val secureTokenStore: SecureTokenStore,
) : MutableAuthTokenProvider {
    @Volatile
    private var cachedAccessToken: String? = null
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    init {
        scope.launch {
            if (cachedAccessToken == null) {
                cachedAccessToken = secureTokenStore.readTokens()?.accessToken
            }
        }
    }

    override suspend fun persistSessionTokens(accessToken: String, refreshToken: String, tokenFamilyId: String) {
        cachedAccessToken = accessToken.takeIf { it.isNotBlank() }
        secureTokenStore.saveTokens(
            StoredSessionTokens(
                accessToken = accessToken,
                refreshToken = refreshToken,
                tokenFamilyId = tokenFamilyId,
            ),
        )
    }

    override suspend fun clearSessionTokens() {
        cachedAccessToken = null
        secureTokenStore.clear()
    }

    override fun currentAccessToken(): String? = cachedAccessToken
}

/**
 * Attaches Bearer authorization header when an access token is available.
 */
class AuthInterceptor(
    private val tokenProvider: AuthTokenProvider,
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val original = chain.request()
        if (original.header("Authorization") != null) {
            return chain.proceed(original)
        }
        val token = tokenProvider.currentAccessToken()
        val request = if (!token.isNullOrBlank()) {
            original.newBuilder()
                .header("Authorization", "Bearer $token")
                .build()
        } else {
            original
        }
        return chain.proceed(request)
    }
}
