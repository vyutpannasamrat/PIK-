package com.pik.core.network

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.concurrent.ConcurrentHashMap
import javax.inject.Inject
import javax.inject.Singleton

/**
 * UI/ViewModel-level request flow control (debouncing, throttling, single-flight, and cancellation).
 * Ensures one intentional user action maps to one intended backend operation.
 */
@Singleton
class RequestFlowController(
    private val clockMs: () -> Long,
) {
    @Inject
    constructor() : this({ System.currentTimeMillis() })
    private val debouncedJobs = ConcurrentHashMap<String, Job>()
    private val inFlightKeys = ConcurrentHashMap.newKeySet<String>()
    private val lastAllowedAtMs = ConcurrentHashMap<String, Long>()

    /**
     * Debounces rapid input (e.g. search queries), cancelling any obsolete pending request.
     */
    fun debounce(
        key: String,
        scope: CoroutineScope,
        delayMs: Long = 350L,
        block: suspend () -> Unit,
    ): Job {
        debouncedJobs.remove(key)?.cancel()
        val job = scope.launch {
            delay(delayMs)
            block()
        }
        debouncedJobs[key] = job
        return job
    }

    /**
     * Prevents double-clicks / duplicate concurrent submissions for the same [key].
     * Returns false if an operation with [key] is already in flight.
     */
    suspend fun <T> singleFlight(key: String, block: suspend () -> T): Result<T> {
        if (!inFlightKeys.add(key)) {
            return Result.failure(IllegalStateException("Operation '$key' already in progress"))
        }
        return try {
            Result.success(block())
        } finally {
            inFlightKeys.remove(key)
        }
    }

    /**
     * Leading-edge throttle for rapid button taps within [windowMs].
     */
    fun tryAcquireThrottle(key: String, windowMs: Long = 1_000L): Boolean {
        val now = clockMs()
        var acquired = false
        lastAllowedAtMs.compute(key) { _, prev ->
            if (prev == null || now - prev >= windowMs) {
                acquired = true
                now
            } else {
                prev
            }
        }
        return acquired
    }

    fun cancelAll(keyPrefix: String = "") {
        debouncedJobs.entries.removeIf { (k, job) ->
            if (k.startsWith(keyPrefix)) {
                job.cancel()
                true
            } else {
                false
            }
        }
    }
}
