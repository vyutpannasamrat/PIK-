plugins {
    id("pik.android.library")
    id("pik.android.hilt")
}

android {
    namespace = "com.pik.core.security"
}

dependencies {
    implementation(projects.core.common)
    implementation(libs.google.tink.android)
    implementation(libs.androidx.biometric)
    implementation(libs.androidx.datastore.preferences)
    implementation(libs.play.integrity)
    testImplementation(libs.junit)
}
