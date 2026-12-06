plugins {
    id("pik.android.library")
    id("pik.android.compose")
}

android {
    namespace = "com.pik.core.designsystem"
}

dependencies {
    implementation(libs.androidx.compose.material.icons)
    testImplementation(libs.junit)
}
