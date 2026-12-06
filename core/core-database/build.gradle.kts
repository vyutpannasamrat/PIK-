plugins {
    id("pik.android.library")
    id("pik.android.hilt")
}

android {
    namespace = "com.pik.core.database"
}

dependencies {
    implementation(projects.core.common)
    implementation(projects.core.security)
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    implementation(libs.androidx.room.paging)
    ksp(libs.androidx.room.compiler)
    implementation(libs.sqlcipher.android)
    implementation(libs.androidx.sqlite)
    testImplementation(projects.core.testing)
}
