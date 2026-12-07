package com.pik.core.network

import okhttp3.HttpUrl.Companion.toHttpUrlOrNull

enum class PikEnvironment {
    LOCAL,
    STAGING,
    PRODUCTION;

    companion object {
        fun parse(raw: String): PikEnvironment = when (raw.trim().lowercase()) {
            "local" -> LOCAL
            "staging" -> STAGING
            "production" -> PRODUCTION
            else -> throw IllegalArgumentException("Unsupported PIK_ENV: '$raw'. Expected local, staging, or production.")
        }
    }
}

data class ValidatedNetworkConfig(
    val environment: PikEnvironment,
    val baseUrl: String,
    val pinConfigs: List<CertificatePinConfig>,
    val isBlocked: Boolean,
    val blockedReason: String? = null,
) {
    fun requireOperational(): ValidatedNetworkConfig {
        if (isBlocked) {
            throw IllegalStateException(blockedReason ?: "Network configuration is BLOCKED for $environment.")
        }
        return this
    }
}

/**
 * Validates environment-specific API base URLs and TLS SPKI pins (GAP-INT-001 / SEC-AUD-001).
 * Never silently falls back to placeholder `.internal` hostnames or unverified certificate pins.
 */
object NetworkEnvironmentValidator {

    private val blockedHostSuffixes = listOf(".internal", ".example", ".invalid")
    private val sha256PinRegex = Regex("^sha256/[A-Za-z0-9+/]{43}=$")
    private val placeholderPin = "sha256/AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA="

    fun validate(
        environmentRaw: String,
        baseUrlRaw: String,
        pinHost: String = "",
        pinSha256Csv: String = "",
    ): ValidatedNetworkConfig {
        val env = PikEnvironment.parse(environmentRaw)
        val trimmedUrl = baseUrlRaw.trim()

        if (trimmedUrl.isEmpty()) {
            val reason = "BLOCKED: $env API_BASE_URL is not configured. Provide -PPIK_API_BASE_URL=https://<host>/."
            if (env == PikEnvironment.LOCAL) throw IllegalArgumentException(reason)
            return ValidatedNetworkConfig(env, "", emptyList(), isBlocked = true, blockedReason = reason)
        }

        val parsed = trimmedUrl.toHttpUrlOrNull()
            ?: throw IllegalArgumentException("Malformed API_BASE_URL: '$trimmedUrl'")

        if (blockedHostSuffixes.any { parsed.host.endsWith(it, ignoreCase = true) }) {
            throw IllegalArgumentException("Forbidden placeholder/internal host in API_BASE_URL: '${parsed.host}'")
        }

        if (env != PikEnvironment.LOCAL && !parsed.isHttps) {
            throw IllegalArgumentException("HTTPS is mandatory for $env API_BASE_URL, got '${parsed.scheme}'.")
        }

        val parsedPins = parsePinConfigs(pinHost.trim(), pinSha256Csv.trim())
        if (env != PikEnvironment.LOCAL && parsedPins.isEmpty()) {
            return ValidatedNetworkConfig(
                environment = env,
                baseUrl = normalizedBaseUrl(trimmedUrl),
                pinConfigs = emptyList(),
                isBlocked = true,
                blockedReason = "BLOCKED: $env requires verified SHA-256 SPKI pins (PIK_TLS_PIN_HOST & PIK_TLS_PIN_SHA256).",
            )
        }

        return ValidatedNetworkConfig(
            environment = env,
            baseUrl = normalizedBaseUrl(trimmedUrl),
            pinConfigs = parsedPins,
            isBlocked = false,
            blockedReason = null,
        )
    }

    private fun parsePinConfigs(pinHost: String, pinSha256Csv: String): List<CertificatePinConfig> {
        if (pinHost.isEmpty() && pinSha256Csv.isEmpty()) return emptyList()
        if (pinHost.isEmpty() || pinSha256Csv.isEmpty()) {
            throw IllegalArgumentException("Both PIK_TLS_PIN_HOST and PIK_TLS_PIN_SHA256 must be provided together.")
        }
        val pins = pinSha256Csv.split(",").map { it.trim() }.filter { it.isNotEmpty() }
        if (pins.isEmpty()) {
            throw IllegalArgumentException("PIK_TLS_PIN_SHA256 must contain at least one verified sha256/... pin.")
        }
        pins.forEach { pin ->
            if (pin == placeholderPin || !sha256PinRegex.matches(pin)) {
                throw IllegalArgumentException("Invalid or placeholder TLS SPKI pin rejected: '$pin'")
            }
        }
        return listOf(CertificatePinConfig(host = pinHost, sha256Pins = pins))
    }

    private fun normalizedBaseUrl(url: String): String = if (url.endsWith("/")) url else "$url/"
}
