plugins {
    id("pik.android.library")
    id("pik.android.hilt")
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.pik.core.network"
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
