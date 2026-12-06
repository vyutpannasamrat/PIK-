plugins {
    id("pik.android.library")
    id("pik.android.hilt")
}

android {
    namespace = "com.pik.core.common"
}

dependencies {
    implementation(libs.kotlinx.coroutines.android)
    testImplementation(libs.junit)
}
