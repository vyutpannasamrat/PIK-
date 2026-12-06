package com.pik.core.network

import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import okhttp3.Protocol
import okhttp3.Request
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class AuthInterceptorTest {

    @Test
    fun `attaches bearer token when present and omits when cleared`() {
        val provider = InMemoryAuthTokenProvider()
        var capturedAuthHeader: String? = null

        val client = OkHttpClient.Builder()
            .addInterceptor(AuthInterceptor(provider))
            .addInterceptor { chain ->
                capturedAuthHeader = chain.request().header("Authorization")
                Response.Builder()
                    .request(chain.request())
                    .protocol(Protocol.HTTP_1_1)
                    .code(200)
                    .message("OK")
                    .body("{}".toResponseBody())
                    .build()
            }
            .build()

        client.newCall(Request.Builder().url("https://api.pik.internal/api/v1/health").build()).execute()
        assertNull(capturedAuthHeader)

        provider.setToken("jwt-token-123")
        client.newCall(Request.Builder().url("https://api.pik.internal/api/v1/health").build()).execute()
        assertEquals("Bearer jwt-token-123", capturedAuthHeader)

        provider.setToken(null)
        client.newCall(Request.Builder().url("https://api.pik.internal/api/v1/health").build()).execute()
        assertNull(capturedAuthHeader)
    }

    @Test
    fun `deserializes health response envelope cleanly`() {
        val json = Json { ignoreUnknownKeys = true }
        val payload = """
            {
              "data": {
                "status": "ok",
                "service": "pik-api",
                "version": "v1",
                "healthy": true,
                "persistenceMode": "local_durable_file",
                "redisConfigured": false
              },
              "correlationId": "corr-123"
            }
        """.trimIndent()

        val decoded = json.decodeFromString<ApiEnvelopeDto<HealthResponseDto>>(payload)
        assertEquals("ok", decoded.data.status)
        assertEquals("local_durable_file", decoded.data.persistenceMode)
        assertEquals("corr-123", decoded.correlationId)
    }
}
