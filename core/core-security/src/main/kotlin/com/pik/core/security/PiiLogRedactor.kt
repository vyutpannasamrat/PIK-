package com.pik.core.security

/**
 * Redacts tokens, sensitive query parameters, emails, and phone numbers before any
 * diagnostic log or crash report is emitted (TM-06 / OWASP MASVS-STORAGE / SEC-17).
 * Benign pagination/filter params (page, limit, sort, cursor, mode) are preserved for debugging.
 */
object PiiLogRedactor {
    private val bearerRegex = Regex("(?i)(bearer\\s+)[A-Za-z0-9\\-._~+/]+=*")
    private val jwtRegex = Regex("eyJ[A-Za-z0-9_-]+\\.[A-Za-z0-9_-]+\\.[A-Za-z0-9_-]+")
    private val emailRegex = Regex("[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}")
    private val querySegmentRegex = Regex("\\?([^\\s]+)")
    private val phoneRegex = Regex("(\\+?\\d[\\d\\s\\-]{7,}\\d)")
    private val safeQueryKeys = setOf("page", "limit", "sort", "cursor", "mode")

    fun redact(input: String): String {
        val redactedQuery = querySegmentRegex.replace(input) { match ->
            val pairs = match.groupValues[1].split("&").map { pair ->
                val idx = pair.indexOf('=')
                if (idx <= 0) {
                    pair
                } else {
                    val key = pair.substring(0, idx)
                    if (key.lowercase() in safeQueryKeys) pair else "$key=[REDACTED]"
                }
            }
            "?${pairs.joinToString("&")}"
        }
        return redactedQuery
            .replace(bearerRegex, "$1[REDACTED_TOKEN]")
            .replace(jwtRegex, "[REDACTED_JWT]")
            .replace(emailRegex, "[REDACTED_EMAIL]")
            .replace(phoneRegex, "[REDACTED_PHONE]")
    }
}
