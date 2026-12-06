plugins {
    id("pik.android.library")
    id("pik.android.hilt")
}

android {
    namespace = "com.pik.core.analytics"
}

dependencies {
    implementation(projects.core.common)
    implementation(projects.core.security)
    testImplementation(libs.junit)
}
