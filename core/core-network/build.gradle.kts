plugins {
    id("pik.android.library")
    id("pik.android.hilt")
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.pik.core.network"

    buildFeatures {
        buildConfig = true
    }

    defaultConfig {
        val pikEnv = (project.findProperty("PIK_ENV") as String?)
            ?.trim()
            ?.lowercase()
            ?.takeIf { it in setOf("local", "staging", "production") }
            ?: "local"
        val defaultLocalUrl = if (pikEnv == "local") "https://10.0.2.2:8443/" else ""
        val apiBaseUrl = (project.findProperty("PIK_API_BASE_URL") as String?)
            ?.trim()
            ?.takeIf { it.isNotBlank() }
            ?: defaultLocalUrl
        val tlsPinHost = (project.findProperty("PIK_TLS_PIN_HOST") as String?)?.trim().orEmpty()
        val tlsPinSha256 = (project.findProperty("PIK_TLS_PIN_SHA256") as String?)?.trim().orEmpty()
        buildConfigField("String", "PIK_ENV", "\"$pikEnv\"")
        buildConfigField("String", "API_BASE_URL", "\"$apiBaseUrl\"")
        buildConfigField("String", "TLS_PIN_HOST", "\"$tlsPinHost\"")
        buildConfigField("String", "TLS_PIN_SHA256", "\"$tlsPinSha256\"")
    }
}

dependencies {
    implementation(projects.core.common)
    implementation(projects.core.security)
    implementation(libs.retrofit)
    implementation(libs.retrofit.kotlinx.serialization)
    implementation(libs.okhttp)
    implementation(libs.okhttp.logging)
    implementation(libs.kotlinx.serialization.json)
    testImplementation(projects.core.testing)
}
