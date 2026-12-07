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
        val apiBaseUrl = (project.findProperty("PIK_API_BASE_URL") as String?)
            ?.takeIf { it.isNotBlank() }
            ?: "https://api.pik.internal/"
        buildConfigField("String", "API_BASE_URL", "\"$apiBaseUrl\"")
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
