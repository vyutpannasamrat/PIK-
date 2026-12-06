plugins {
    id("pik.android.library")
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.pik.domain"
}

dependencies {
    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.kotlinx.serialization.json)
    testImplementation(libs.junit)
}
