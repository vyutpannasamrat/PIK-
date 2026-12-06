package com.pik.core.analytics

import com.pik.core.security.PiiLogRedactor

/**
 * Privacy-by-design telemetry wrapper (OWASP MASVS-PRIVACY / TM-06).
 * Blocks private message bodies, financial amounts, and questionnaire answers,
 * and redacts any accidental PII in attribute values.
 */
class PikTelemetryTracker {
    private val blockedKeys = setOf("message_body", "plaintext", "password", "token", "otp", "answer_text", "amount")

    fun sanitizeAttributes(raw: Map<String, String>): Map<String, String> {
        return raw.entries
            .filterNot { (k, _) -> k.lowercase() in blockedKeys }
            .associate { (k, v) -> k to PiiLogRedactor.redact(v) }
    }
}
