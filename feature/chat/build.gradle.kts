plugins {
    id("pik.android.feature")
}

android {
    namespace = "com.pik.feature.chat"
}

dependencies {
    implementation(libs.androidx.work.runtime.ktx)
}
