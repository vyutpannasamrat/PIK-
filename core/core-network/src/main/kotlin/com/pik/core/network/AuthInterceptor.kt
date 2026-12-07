package com.pik.core.network

import com.pik.core.security.StoredSessionTokens
import com.pik.core.security.TokenVault
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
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
    suspend fun currentRefreshToken(): String?
    suspend fun clearSessionTokens()
}

/**
 * Default in-memory provider for unit tests without Android Context / Keystore.
 */
@Singleton
class InMemoryAuthTokenProvider @Inject constructor() : MutableAuthTokenProvider {
    @Volatile
    private var token: String? = null

    @Volatile
    private var refresh: String? = null

    fun setToken(accessToken: String?) {
        token = accessToken?.takeIf { it.isNotBlank() }
    }

    override suspend fun persistSessionTokens(accessToken: String, refreshToken: String, tokenFamilyId: String) {
        setToken(accessToken)
        refresh = refreshToken.takeIf { it.isNotBlank() }
    }

    override suspend fun currentRefreshToken(): String? = refresh

    override suspend fun clearSessionTokens() {
        token = null
        refresh = null
    }

    override fun currentAccessToken(): String? = token
}

/**
 * Keystore-backed persistent AuthTokenProvider (SEC-02 / REM-003).
 * Synchronizes token reads/writes via Mutex and hydrates lazily on cold start so
 * concurrent OkHttp requests never observe a partial state or stale null token.
 */
@Singleton
class PersistentAuthTokenProvider @Inject constructor(
    private val tokenVault: TokenVault,
) : MutableAuthTokenProvider {
    private val mutex = Mutex()

    @Volatile
    private var hydrated = false

    @Volatile
    private var cachedAccessToken: String? = null

    @Volatile
    private var cachedRefreshToken: String? = null

    private suspend fun ensureHydrated() {
        if (hydrated) return
        mutex.withLock {
            if (!hydrated) {
                val stored = runCatching { tokenVault.readTokens() }.getOrNull()
                cachedAccessToken = stored?.accessToken?.takeIf { it.isNotBlank() }
                cachedRefreshToken = stored?.refreshToken?.takeIf { it.isNotBlank() }
                hydrated = true
            }
        }
    }

    override suspend fun persistSessionTokens(accessToken: String, refreshToken: String, tokenFamilyId: String) {
        mutex.withLock {
            val cleanAccess = accessToken.takeIf { it.isNotBlank() }
            val cleanRefresh = refreshToken.takeIf { it.isNotBlank() }
            if (cleanAccess == null) {
                cachedAccessToken = null
                cachedRefreshToken = null
                tokenVault.clear()
            } else {
                tokenVault.saveTokens(
                    StoredSessionTokens(
                        accessToken = cleanAccess,
                        refreshToken = cleanRefresh.orEmpty(),
                        tokenFamilyId = tokenFamilyId,
                    ),
                )
                cachedAccessToken = cleanAccess
                cachedRefreshToken = cleanRefresh
            }
            hydrated = true
        }
    }

    override suspend fun currentRefreshToken(): String? {
        ensureHydrated()
        return cachedRefreshToken
    }

    override suspend fun clearSessionTokens() {
        mutex.withLock {
            cachedAccessToken = null
            cachedRefreshToken = null
            hydrated = true
            tokenVault.clear()
        }
    }

    override fun currentAccessToken(): String? {
        if (!hydrated) {
            runBlocking { ensureHydrated() }
        }
        return cachedAccessToken
    }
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
