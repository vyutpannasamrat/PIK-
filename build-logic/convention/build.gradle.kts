import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    `kotlin-dsl`
}

group = "com.pik.buildlogic"

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_21)
    }
}

dependencies {
    compileOnly(libs.android.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)
    compileOnly(libs.ksp.gradlePlugin)
    compileOnly(libs.compose.gradlePlugin)
}

gradlePlugin {
    plugins {
        register("androidApplication") {
            id = "pik.android.application"
            implementationClass = "PikAndroidApplicationConventionPlugin"
        }
        register("androidLibrary") {
            id = "pik.android.library"
            implementationClass = "PikAndroidLibraryConventionPlugin"
        }
        register("androidCompose") {
            id = "pik.android.compose"
            implementationClass = "PikAndroidComposeConventionPlugin"
        }
        register("androidHilt") {
            id = "pik.android.hilt"
            implementationClass = "PikAndroidHiltConventionPlugin"
        }
        register("androidFeature") {
            id = "pik.android.feature"
            implementationClass = "PikAndroidFeatureConventionPlugin"
        }
    }
}
