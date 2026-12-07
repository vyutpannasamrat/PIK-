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
    implementation(libs.firebase.messaging)
    testImplementation(libs.junit)
    testImplementation(libs.mockk)
    testImplementation(libs.kotlinx.coroutines.test)
}
