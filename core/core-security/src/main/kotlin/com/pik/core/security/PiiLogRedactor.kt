package com.pik.core.security

/**
 * Redacts tokens, query parameters, emails, and phone numbers before any
 * diagnostic log or crash report is emitted (TM-06 / OWASP MASVS-STORAGE).
 */
object PiiLogRedactor {
    private val bearerRegex = Regex("(?i)(bearer\\s+)[A-Za-z0-9\\-._~+/]+=*")
    private val jwtRegex = Regex("eyJ[A-Za-z0-9_-]+\\.[A-Za-z0-9_-]+\\.[A-Za-z0-9_-]+")
    private val emailRegex = Regex("[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}")
    private val queryParamRegex = Regex("(\\?[^\\s]+)")
    private val phoneRegex = Regex("(\\+?\\d[\\d\\s\\-]{7,}\\d)")

    fun redact(input: String): String {
        return input
            .replace(bearerRegex, "$1[REDACTED_TOKEN]")
            .replace(jwtRegex, "[REDACTED_JWT]")
            .replace(emailRegex, "[REDACTED_EMAIL]")
            .replace(queryParamRegex, "?[REDACTED_QUERY]")
            .replace(phoneRegex, "[REDACTED_PHONE]")
    }
}
