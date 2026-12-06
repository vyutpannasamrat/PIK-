plugins {
    id("pik.android.library")
    id("pik.android.compose")
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.pik.core.navigation"
}

dependencies {
    implementation(libs.androidx.navigation.compose)
    implementation(libs.kotlinx.serialization.json)
}
