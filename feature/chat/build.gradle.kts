plugins {
    id("pik.android.feature")
}

android {
    namespace = "com.pik.feature.chat"
}

dependencies {
    implementation(projects.core.database)
    implementation(projects.core.security)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.work.runtime.ktx)
}
