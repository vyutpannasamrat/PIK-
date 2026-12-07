package com.pik.core.network

import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class NetworkConfigRegressionTest {

    @Test
    fun `BuildConfig API_BASE_URL is configured with https scheme`() {
        assertTrue(BuildConfig.API_BASE_URL.startsWith("https://"))
    }

    @Test
    fun `NetworkModule buildOkHttpClient attaches certificate pinner when pins provided`() {
        val client = NetworkModule.buildOkHttpClient(
            isDebug = false,
            pinConfigs = listOf(
                CertificatePinConfig(
                    host = "api.pik.internal",
                    sha256Pins = listOf("sha256/AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA="),
                ),
            ),
            logger = {},
        )
        assertNotNull(client.certificatePinner)
        assertTrue(client.certificatePinner.pins.isNotEmpty())
    }

    @Test
    fun `MutableAuthTokenProvider persists and clears access token`() = runBlocking {
        val provider: MutableAuthTokenProvider = InMemoryAuthTokenProvider()
        assertNull(provider.currentAccessToken())
        provider.persistSessionTokens("acc-123", "ref-456", "fam-789")
        assertEquals("acc-123", provider.currentAccessToken())
        provider.clearSessionTokens()
        assertNull(provider.currentAccessToken())
    }
}
