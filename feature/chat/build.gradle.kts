plugins {
    id("pik.android.feature")
}

android {
    namespace = "com.pik.feature.chat"
}

dependencies {
    implementation(projects.core.security)
    implementation(libs.androidx.work.runtime.ktx)
}
