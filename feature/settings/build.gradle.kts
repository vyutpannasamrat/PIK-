plugins {
    id("pik.android.feature")
}

android {
    namespace = "com.pik.feature.settings"
}

dependencies {
    implementation(projects.core.security)
    implementation(projects.core.notifications)
}
