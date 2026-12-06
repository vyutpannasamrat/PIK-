plugins {
    id("pik.android.library")
    id("pik.android.hilt")
}

android {
    namespace = "com.pik.data"
}

dependencies {
    implementation(projects.core.common)
    implementation(projects.core.database)
    implementation(projects.core.network)
    implementation(projects.core.notifications)
    implementation(projects.core.security)
    implementation(projects.domain)
    implementation(libs.kotlinx.coroutines.android)
    testImplementation(projects.core.testing)
}
