package com.pik.core.network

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
 * Default no-op provider bound until an authenticated session is established.
 */
@Singleton
class InMemoryAuthTokenProvider @Inject constructor() : AuthTokenProvider {
    @Volatile
    private var token: String? = null

    fun setToken(accessToken: String?) {
        token = accessToken?.takeIf { it.isNotBlank() }
    }

    override fun currentAccessToken(): String? = token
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
