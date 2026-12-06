plugins {
    id("pik.android.library")
    id("pik.android.hilt")
}

android {
    namespace = "com.pik.core.notifications"
}

dependencies {
    implementation(projects.core.common)
    implementation(projects.core.security)
    implementation(libs.androidx.work.runtime.ktx)
    testImplementation(libs.junit)
}
