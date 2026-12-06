plugins {
    id("pik.android.library")
}

android {
    namespace = "com.pik.core.testing"
}

dependencies {
    api(libs.junit)
    api(libs.kotlinx.coroutines.test)
    api(libs.turbine)
    api(libs.mockk)
}
