plugins {
    id("pik.android.feature")
}

android {
    namespace = "com.pik.feature.expenses"
}

dependencies {
    implementation(projects.core.database)
}
