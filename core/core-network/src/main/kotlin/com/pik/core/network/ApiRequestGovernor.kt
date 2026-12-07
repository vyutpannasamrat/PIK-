package com.pik.core.network

import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.Protocol
import okhttp3.Request
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody
import okio.Buffer
import java.io.IOException
import java.security.MessageDigest
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicInteger
import java.util.concurrent.atomic.AtomicLong
import javax.inject.Inject
import javax.inject.Singleton

data class ApiRequestMetrics(
    val totalDispatched: Long,
    val cacheHits: Long,
    val duplicatesBlocked: Long,
    val throttledRequests: Long,
    val boundedRetries: Long,
    val requestsInCurrentMinute: Int,
    val spikeDetected: Boolean,
)

/**
 * Central API Request Governance & Rate Control Layer:
 * - Prevents duplicate concurrent mutating submissions (409 DUPLICATE_IN_FLIGHT_REQUEST)
 * - Injects Idempotency-Key headers on mutations (POST/PUT/PATCH/DELETE)
 * - Caches safe GET responses for a short TTL and invalidates on mutations
 * - Enforces client-side sliding-window throttling + respects server 429 Retry-After
 * - Enforces strictly bounded retries (max 1 transient retry on safe/idempotent requests; NEVER infinite)
 * - Tracks global request volume and flags unexpected request spikes
 */
@Singleton
class ApiRequestGovernor(
    private val clockMs: () -> Long = { System.currentTimeMillis() },
    private val getCacheTtlMs: Long = DEFAULT_GET_CACHE_TTL_MS,
    private val throttleWindowMs: Long = DEFAULT_THROTTLE_WINDOW_MS,
    private val maxRequestsPerEndpointWindow: Int = DEFAULT_MAX_REQUESTS_PER_WINDOW,
    private val spikeThresholdPerMinute: Int = DEFAULT_SPIKE_THRESHOLD_PER_MIN,
) : Interceptor {

    @Inject
    constructor() : this(
        clockMs = { System.currentTimeMillis() },
        getCacheTtlMs = DEFAULT_GET_CACHE_TTL_MS,
        throttleWindowMs = DEFAULT_THROTTLE_WINDOW_MS,
        maxRequestsPerEndpointWindow = DEFAULT_MAX_REQUESTS_PER_WINDOW,
        spikeThresholdPerMinute = DEFAULT_SPIKE_THRESHOLD_PER_MIN,
    )

    private data class CachedGetEntry(
        val code: Int,
        val message: String,
        val contentType: String?,
        val bodyBytes: ByteArray,
        val expiresAtMs: Long,
    )

    private val inFlightMutations = ConcurrentHashMap.newKeySet<String>()
    private val getCache = ConcurrentHashMap<String, CachedGetEntry>()
    private val endpointWindows = ConcurrentHashMap<String, ArrayDeque<Long>>()
    private val cooldownUntilByEndpoint = ConcurrentHashMap<String, Long>()
    private val minuteTimestamps = ArrayDeque<Long>()

    private val totalDispatched = AtomicLong(0)
    private val cacheHits = AtomicLong(0)
    private val duplicatesBlocked = AtomicLong(0)
    private val throttledRequests = AtomicLong(0)
    private val boundedRetries = AtomicLong(0)

    override fun intercept(chain: Interceptor.Chain): Response {
        val original = chain.request()
        val now = clockMs()
        val method = original.method.uppercase()
        val isMutation = method in MUTATING_METHODS
        val endpointKey = "${method}:${original.url.encodedPath}"

        // 1. Short-TTL GET cache check (unless Cache-Control: no-store)
        val noStore = original.header("Cache-Control")?.contains("no-store", ignoreCase = true) == true
        if (method == "GET" && !noStore && !original.url.encodedPath.endsWith("/health")) {
            val cacheKey = original.url.toString()
            val cached = getCache[cacheKey]
            if (cached != null && now < cached.expiresAtMs) {
                cacheHits.incrementAndGet()
                return Response.Builder()
                    .request(original)
                    .protocol(Protocol.HTTP_1_1)
                    .code(cached.code)
                    .message(cached.message)
                    .header("X-Pik-Cache", "HIT")
                    .body(cached.bodyBytes.toResponseBody(cached.contentType?.toMediaTypeOrNull()))
                    .build()
            }
        }

        // 2. Respect server 429 cooldown & client-side sliding-window throttle
        val cooldownUntil = cooldownUntilByEndpoint[endpointKey] ?: 0L
        if (now < cooldownUntil || !allowWithinWindow(endpointKey, now)) {
            throttledRequests.incrementAndGet()
            return syntheticErrorResponse(
                request = original,
                code = 429,
                errorCode = "CLIENT_THROTTLED",
                message = "Too many requests. Please wait briefly before retrying.",
            )
        }

        // 3. Duplicate in-flight mutation guard + Idempotency-Key injection
        val mutationFingerprint = if (isMutation) buildMutationFingerprint(original) else null
        if (mutationFingerprint != null && !inFlightMutations.add(mutationFingerprint)) {
            duplicatesBlocked.incrementAndGet()
            return syntheticErrorResponse(
                request = original,
                code = 409,
                errorCode = "DUPLICATE_IN_FLIGHT_REQUEST",
                message = "Request already in progress.",
            )
        }

        val requestWithIdempotency = if (isMutation && original.header("Idempotency-Key").isNullOrBlank()) {
            original.newBuilder()
                .header("Idempotency-Key", UUID.randomUUID().toString())
                .build()
        } else {
            original
        }

        try {
            recordGlobalRequest(now)
            totalDispatched.incrementAndGet()

            // 4. Controlled execution: at most 1 bounded retry ONLY for GET/HEAD or keyed mutations on 502/503/504/IOException
            val canBoundedRetry = !isMutation || !requestWithIdempotency.header("Idempotency-Key").isNullOrBlank()
            var response = executeOnceOrThrow(chain, requestWithIdempotency, canBoundedRetry)

            if (response.code == 429) {
                val retryAfterSec = response.header("Retry-After")?.toLongOrNull()?.coerceIn(1L, 60L) ?: 2L
                cooldownUntilByEndpoint[endpointKey] = clockMs() + (retryAfterSec * 1_000L)
                return response
            }

            if (canBoundedRetry && response.code in RETRYABLE_SERVER_CODES) {
                response.close()
                boundedRetries.incrementAndGet()
                totalDispatched.incrementAndGet()
                response = chain.proceed(requestWithIdempotency)
            }

            if (isMutation && response.isSuccessful) {
                invalidateCacheForMutation(original.url.encodedPath)
            } else if (method == "GET" && response.isSuccessful && !noStore && !original.url.encodedPath.endsWith("/health")) {
                val peek = response.peekBody(MAX_CACHEABLE_BYTES)
                val bytes = peek.bytes()
                getCache[original.url.toString()] = CachedGetEntry(
                    code = response.code,
                    message = response.message,
                    contentType = response.body?.contentType()?.toString(),
                    bodyBytes = bytes,
                    expiresAtMs = clockMs() + getCacheTtlMs,
                )
            }

            return response
        } finally {
            if (mutationFingerprint != null) {
                inFlightMutations.remove(mutationFingerprint)
            }
        }
    }

    private fun executeOnceOrThrow(
        chain: Interceptor.Chain,
        request: Request,
        canBoundedRetry: Boolean,
    ): Response {
        return try {
            chain.proceed(request)
        } catch (io: IOException) {
            if (!canBoundedRetry) throw io
            boundedRetries.incrementAndGet()
            totalDispatched.incrementAndGet()
            chain.proceed(request)
        }
    }

    private fun allowWithinWindow(endpointKey: String, nowMs: Long): Boolean {
        val queue = endpointWindows.getOrPut(endpointKey) { ArrayDeque() }
        synchronized(queue) {
            val cutoff = nowMs - throttleWindowMs
            while (queue.isNotEmpty() && queue.first() <= cutoff) {
                queue.removeFirst()
            }
            if (queue.size >= maxRequestsPerEndpointWindow) {
                return false
            }
            queue.addLast(nowMs)
            return true
        }
    }

    private fun recordGlobalRequest(nowMs: Long) {
        synchronized(minuteTimestamps) {
            val cutoff = nowMs - 60_000L
            while (minuteTimestamps.isNotEmpty() && minuteTimestamps.first() <= cutoff) {
                minuteTimestamps.removeFirst()
            }
            minuteTimestamps.addLast(nowMs)
        }
    }

    fun metricsSnapshot(): ApiRequestMetrics {
        val now = clockMs()
        val perMin = synchronized(minuteTimestamps) {
            val cutoff = now - 60_000L
            while (minuteTimestamps.isNotEmpty() && minuteTimestamps.first() <= cutoff) {
                minuteTimestamps.removeFirst()
            }
            minuteTimestamps.size
        }
        return ApiRequestMetrics(
            totalDispatched = totalDispatched.get(),
            cacheHits = cacheHits.get(),
            duplicatesBlocked = duplicatesBlocked.get(),
            throttledRequests = throttledRequests.get(),
            boundedRetries = boundedRetries.get(),
            requestsInCurrentMinute = perMin,
            spikeDetected = perMin >= spikeThresholdPerMinute,
        )
    }

    fun clearCache() {
        getCache.clear()
    }

    private fun invalidateCacheForMutation(encodedPath: String) {
        val segments = encodedPath.trim('/').split('/')
        val prefix = if (segments.size >= 3) "/${segments.take(3).joinToString("/")}" else encodedPath
        getCache.keys.removeIf { it.contains(prefix) }
    }

    private fun buildMutationFingerprint(request: Request): String {
        val bodyHash = request.body?.let { body ->
            val buffer = Buffer()
            body.writeTo(buffer)
            val digest = MessageDigest.getInstance("SHA-256").digest(buffer.readByteArray())
            digest.joinToString("") { "%02x".format(it) }
        } ?: "empty"
        return "${request.method}:${request.url.encodedPath}:$bodyHash"
    }

    private fun syntheticErrorResponse(
        request: Request,
        code: Int,
        errorCode: String,
        message: String,
    ): Response {
        val correlationId = request.header("X-Correlation-Id") ?: UUID.randomUUID().toString()
        val json = """{"error":{"code":"$errorCode","message":"$message","correlationId":"$correlationId"}}"""
        return Response.Builder()
            .request(request)
            .protocol(Protocol.HTTP_1_1)
            .code(code)
            .message(errorCode)
            .header("X-Correlation-Id", correlationId)
            .body(json.toResponseBody("application/json".toMediaTypeOrNull()))
            .build()
    }

    companion object {
        private val MUTATING_METHODS = setOf("POST", "PUT", "PATCH", "DELETE")
        private val RETRYABLE_SERVER_CODES = setOf(502, 503, 504)
        private const val DEFAULT_GET_CACHE_TTL_MS = 5_000L
        private const val DEFAULT_THROTTLE_WINDOW_MS = 10_000L
        private const val DEFAULT_MAX_REQUESTS_PER_WINDOW = 30
        private const val DEFAULT_SPIKE_THRESHOLD_PER_MIN = 120
        private const val MAX_CACHEABLE_BYTES = 1_048_576L
    }
}
