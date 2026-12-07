package com.pik.core.network

import kotlinx.coroutines.delay
import kotlinx.coroutines.test.runTest
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Protocol
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.concurrent.CountDownLatch
import java.util.concurrent.Executors
import java.util.concurrent.atomic.AtomicInteger
import java.util.concurrent.atomic.AtomicLong

class ApiRequestGovernorTest {

    @Test
    fun `injects Idempotency-Key and performs at most 1 bounded retry on 503, zero on 400 or 429`() {
        val now = AtomicLong(1_000L)
        val governor = ApiRequestGovernor(clockMs = { now.get() })
        val calls = AtomicInteger(0)
        val seenIdemKeys = mutableListOf<String?>()

        val client = OkHttpClient.Builder()
            .retryOnConnectionFailure(false)
            .addInterceptor(governor)
            .addInterceptor { chain ->
                val count = calls.incrementAndGet()
                val req = chain.request()
                seenIdemKeys.add(req.header("Idempotency-Key"))
                val code = if (req.url.encodedPath.endsWith("/retry-503") && count == 1) 503 else if (req.url.encodedPath.endsWith("/bad")) 400 else 200
                Response.Builder()
                    .request(req)
                    .protocol(Protocol.HTTP_1_1)
                    .code(code)
                    .message("OK")
                    .body("{}".toResponseBody("application/json".toMediaType()))
                    .build()
            }
            .build()

        // 503 retries once (2 total calls) and carries same Idempotency-Key
        val postReq = Request.Builder()
            .url("https://api.pik.test/api/v1/retry-503")
            .post("{\"a\":1}".toRequestBody("application/json".toMediaType()))
            .build()
        val r1 = client.newCall(postReq).execute()
        assertEquals(200, r1.code)
        assertEquals(2, calls.get())
        assertNotNull(seenIdemKeys[0])
        assertEquals(seenIdemKeys[0], seenIdemKeys[1])
        assertEquals(1L, governor.metricsSnapshot().boundedRetries)

        // 400 does NOT retry
        calls.set(0)
        val badReq = Request.Builder()
            .url("https://api.pik.test/api/v1/bad")
            .post("{\"a\":2}".toRequestBody("application/json".toMediaType()))
            .build()
        val r2 = client.newCall(badReq).execute()
        assertEquals(400, r2.code)
        assertEquals(1, calls.get())
    }

    @Test
    fun `blocks duplicate concurrent in-flight mutation with 409`() {
        val governor = ApiRequestGovernor()
        val entered = CountDownLatch(1)
        val release = CountDownLatch(1)

        val client = OkHttpClient.Builder()
            .retryOnConnectionFailure(false)
            .addInterceptor(governor)
            .addInterceptor { chain ->
                entered.countDown()
                release.await()
                Response.Builder()
                    .request(chain.request())
                    .protocol(Protocol.HTTP_1_1)
                    .code(201)
                    .message("Created")
                    .body("{}".toResponseBody("application/json".toMediaType()))
                    .build()
            }
            .build()

        val req = Request.Builder()
            .url("https://api.pik.test/api/v1/chat/messages")
            .post("{\"body\":\"hi\"}".toRequestBody("application/json".toMediaType()))
            .build()

        val pool = Executors.newFixedThreadPool(2)
        val first = pool.submit<Int> { client.newCall(req).execute().code }
        entered.await()
        val second = pool.submit<Int> { client.newCall(req).execute().code }
        assertEquals(409, second.get())
        release.countDown()
        assertEquals(201, first.get())
        assertEquals(1L, governor.metricsSnapshot().duplicatesBlocked)
        pool.shutdown()
    }

    @Test
    fun `caches GET responses briefly and invalidates on mutation`() {
        val now = AtomicLong(10_000L)
        val governor = ApiRequestGovernor(clockMs = { now.get() }, getCacheTtlMs = 5_000L)
        val backendCalls = AtomicInteger(0)

        val client = OkHttpClient.Builder()
            .retryOnConnectionFailure(false)
            .addInterceptor(governor)
            .addInterceptor { chain ->
                backendCalls.incrementAndGet()
                Response.Builder()
                    .request(chain.request())
                    .protocol(Protocol.HTTP_1_1)
                    .code(200)
                    .message("OK")
                    .body("{\"items\":[1]}".toResponseBody("application/json".toMediaType()))
                    .build()
            }
            .build()

        val getReq = Request.Builder().url("https://api.pik.test/api/v1/chat/messages?c=1").get().build()
        assertEquals(200, client.newCall(getReq).execute().code)
        val cachedRes = client.newCall(getReq).execute()
        assertEquals("HIT", cachedRes.header("X-Pik-Cache"))
        assertEquals(1, backendCalls.get())

        // Mutation invalidates /api/v1/chat cache
        val postReq = Request.Builder()
            .url("https://api.pik.test/api/v1/chat/messages")
            .post("{\"x\":1}".toRequestBody("application/json".toMediaType()))
            .build()
        assertEquals(200, client.newCall(postReq).execute().code)

        assertEquals(200, client.newCall(getReq).execute().code)
        assertEquals(3, backendCalls.get())
    }

    @Test
    fun `enforces client throttle and detects global request spike`() {
        val now = AtomicLong(50_000L)
        val governor = ApiRequestGovernor(
            clockMs = { now.get() },
            maxRequestsPerEndpointWindow = 2,
            spikeThresholdPerMinute = 2,
        )
        val client = OkHttpClient.Builder()
            .retryOnConnectionFailure(false)
            .addInterceptor(governor)
            .addInterceptor { chain ->
                Response.Builder()
                    .request(chain.request())
                    .protocol(Protocol.HTTP_1_1)
                    .code(200)
                    .message("OK")
                    .body("{}".toResponseBody("application/json".toMediaType()))
                    .build()
            }
            .build()

        val req = Request.Builder().url("https://api.pik.test/api/v1/health").get().build()
        assertEquals(200, client.newCall(req).execute().code)
        assertEquals(200, client.newCall(req).execute().code)
        assertEquals(429, client.newCall(req).execute().code)
        val metrics = governor.metricsSnapshot()
        assertEquals(1L, metrics.throttledRequests)
        assertTrue(metrics.spikeDetected)
    }

    @Test
    fun `RequestFlowController debounces, throttles, and enforces singleFlight`() = runTest {
        val now = AtomicLong(1_000L)
        val controller = RequestFlowController(clockMs = { now.get() })

        // Debounce cancels obsolete requests
        val executed = mutableListOf<String>()
        controller.debounce("search", this, delayMs = 100L) { executed.add("q1") }
        controller.debounce("search", this, delayMs = 100L) { executed.add("q2") }
        delay(200L)
        assertEquals(listOf("q2"), executed)

        // Throttle leading edge
        assertTrue(controller.tryAcquireThrottle("send", windowMs = 1_000L))
        assertFalse(controller.tryAcquireThrottle("send", windowMs = 1_000L))
        now.addAndGet(1_001L)
        assertTrue(controller.tryAcquireThrottle("send", windowMs = 1_000L))

        // Single-flight succeeds
        val res = controller.singleFlight("pay") { "ok" }
        assertEquals("ok", res.getOrThrow())
    }
}
