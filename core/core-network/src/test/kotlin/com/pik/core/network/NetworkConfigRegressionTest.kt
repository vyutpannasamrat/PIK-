package com.pik.core.network

import com.pik.core.security.StoredSessionTokens
import com.pik.core.security.TokenVault
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.runBlocking
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Protocol
import okhttp3.Request
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test

private class FakeTokenVault : TokenVault {
    private var stored: StoredSessionTokens? = null

    override suspend fun saveTokens(tokens: StoredSessionTokens) {
        stored = tokens
    }

    override suspend fun readTokens(): StoredSessionTokens? = stored

    override suspend fun clear() {
        stored = null
    }
}

class NetworkConfigRegressionTest {

    private val sampleValidPin = "sha256/47DEQpj8HBSa+/TImW+5JCeuQeRkm5NMpJWZG3hSuFU="

    @Test
    fun `environment configuration selects local URL and rejects internal placeholder hosts`() {
        val local = NetworkEnvironmentValidator.validate("local", "https://10.0.2.2:8443")
        assertEquals(PikEnvironment.LOCAL, local.environment)
        assertEquals("https://10.0.2.2:8443/", local.baseUrl)
        assertFalse(local.isBlocked)

        assertThrows(IllegalArgumentException::class.java) {
            NetworkEnvironmentValidator.validate("local", "https://api.pik.internal/")
        }
        assertThrows(IllegalArgumentException::class.java) {
            NetworkEnvironmentValidator.validate("production", "not-a-valid-url")
        }
    }

    @Test
    fun `staging and production require HTTPS and fail closed when verified pins are missing`() {
        assertThrows(IllegalArgumentException::class.java) {
            NetworkEnvironmentValidator.validate(
                environmentRaw = "staging",
                baseUrlRaw = "http://staging.pik.example.org/",
                pinHost = "staging.pik.example.org",
                pinSha256Csv = sampleValidPin,
            )
        }
        assertThrows(IllegalArgumentException::class.java) {
            NetworkEnvironmentValidator.validate(
                environmentRaw = "production",
                baseUrlRaw = "http://api.pik.app/",
                pinHost = "api.pik.app",
                pinSha256Csv = sampleValidPin,
            )
        }

        val blockedProd = NetworkEnvironmentValidator.validate(
            environmentRaw = "production",
            baseUrlRaw = "https://api.pik.app/",
            pinHost = "",
            pinSha256Csv = "",
        )
        assertTrue(blockedProd.isBlocked)
        assertThrows(IllegalStateException::class.java) {
            blockedProd.requireOperational()
        }
    }

    @Test
    fun `placeholder pin is rejected and verified pins attach to OkHttpClient`() {
        assertThrows(IllegalArgumentException::class.java) {
            NetworkEnvironmentValidator.validate(
                environmentRaw = "production",
                baseUrlRaw = "https://api.pik.app/",
                pinHost = "api.pik.app",
                pinSha256Csv = "sha256/AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA=",
            )
        }

        val prod = NetworkEnvironmentValidator.validate(
            environmentRaw = "production",
            baseUrlRaw = "https://api.pik.app/",
            pinHost = "api.pik.app",
            pinSha256Csv = sampleValidPin,
        ).requireOperational()

        val client = NetworkModule.buildOkHttpClient(
            isDebug = false,
            pinConfigs = prod.pinConfigs,
            logger = {},
        )
        assertNotNull(client.certificatePinner)
        assertEquals(1, client.certificatePinner.pins.size)
        assertEquals("api.pik.app", client.certificatePinner.pins.first().pattern)
    }

    @Test
    fun `tokens survive PersistentAuthTokenProvider re-instantiation and clear on logout or deletion`() = runBlocking {
        val vault = FakeTokenVault()
        val provider1 = PersistentAuthTokenProvider(vault)
        assertNull(provider1.currentAccessToken())

        provider1.persistSessionTokens("acc-jwt-1", "ref-jwt-1", "fam-1")
        assertEquals("acc-jwt-1", provider1.currentAccessToken())
        assertEquals("ref-jwt-1", provider1.currentRefreshToken())

        // Simulate process restart with a fresh provider backed by the same TokenVault
        val provider2 = PersistentAuthTokenProvider(vault)
        assertEquals("acc-jwt-1", provider2.currentAccessToken())
        assertEquals("ref-jwt-1", provider2.currentRefreshToken())

        // Simulate logout / DSAR account deletion
        provider2.clearSessionTokens()
        assertNull(provider2.currentAccessToken())
        assertNull(provider2.currentRefreshToken())
        assertNull(vault.readTokens())
    }

    @Test
    fun `missing token produces unauthenticated request and concurrent reads stay consistent`() = runBlocking {
        val vault = FakeTokenVault()
        val provider = PersistentAuthTokenProvider(vault)

        var capturedAuthHeader: String? = "non-null-sentinel"
        val client = OkHttpClient.Builder()
            .addInterceptor(AuthInterceptor(provider))
            .addInterceptor { chain ->
                capturedAuthHeader = chain.request().header("Authorization")
                Response.Builder()
                    .request(chain.request())
                    .protocol(Protocol.HTTP_1_1)
                    .code(401)
                    .message("Unauthorized")
                    .body("{}".toResponseBody("application/json".toMediaType()))
                    .build()
            }
            .build()

        client.newCall(Request.Builder().url("https://localhost:8443/api/v1/profiles/me").build()).execute().close()
        assertNull(capturedAuthHeader)

        provider.persistSessionTokens("concurrent-access", "concurrent-refresh", "fam-2")
        val reads = (1..16).map {
            async { provider.currentAccessToken() }
        }.awaitAll()
        assertTrue(reads.all { it == "concurrent-access" })
    }
}
