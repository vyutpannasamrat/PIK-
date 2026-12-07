plugins {
    id("pik.android.application")
    id("pik.android.compose")
    id("pik.android.hilt")
}

if (file("google-services.json").exists()) {
    apply(plugin = "com.google.gms.google-services")
}

android {
    namespace = "com.pik.app"

    defaultConfig {
        applicationId = "com.pik.app"
        versionCode = 1
        versionName = "0.1.0-alpha"
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
        debug {
            isMinifyEnabled = false
        }
    }
}

dependencies {
    implementation(projects.core.common)
    implementation(projects.core.designsystem)
    implementation(projects.core.database)
    implementation(projects.core.network)
    implementation(projects.core.security)
    implementation(projects.core.navigation)
    implementation(projects.core.analytics)
    implementation(projects.core.notifications)
    implementation(projects.domain)
    implementation(projects.data)

    implementation(projects.feature.authentication)
    implementation(projects.feature.onboarding)
    implementation(projects.feature.verification)
    implementation(projects.feature.profile)
    implementation(projects.feature.discovery)
    implementation(projects.feature.matching)
    implementation(projects.feature.social)
    implementation(projects.feature.feed)
    implementation(projects.feature.stories)
    implementation(projects.feature.chat)
    implementation(projects.feature.calls)
    implementation(projects.feature.connection)
    implementation(projects.feature.intelligence)
    implementation(projects.feature.expenses)
    implementation(projects.feature.gifts)
    implementation(projects.feature.recommendations)
    implementation(projects.feature.promises)
    implementation(projects.feature.selfcare)
    implementation(projects.feature.achievements)
    implementation(projects.feature.settings)
    implementation(projects.feature.safety)
    implementation(projects.feature.support)

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.navigation.compose)
}
