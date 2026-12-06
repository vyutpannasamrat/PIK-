pluginManagement {
    includeBuild("build-logic")
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Pik"

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

include(":app")

// Core modules (9)
include(":core:common")
project(":core:common").projectDir = file("core/core-common")
include(":core:designsystem")
project(":core:designsystem").projectDir = file("core/core-designsystem")
include(":core:database")
project(":core:database").projectDir = file("core/core-database")
include(":core:network")
project(":core:network").projectDir = file("core/core-network")
include(":core:security")
project(":core:security").projectDir = file("core/core-security")
include(":core:navigation")
project(":core:navigation").projectDir = file("core/core-navigation")
include(":core:analytics")
project(":core:analytics").projectDir = file("core/core-analytics")
include(":core:notifications")
project(":core:notifications").projectDir = file("core/core-notifications")
include(":core:testing")
project(":core:testing").projectDir = file("core/core-testing")

// Shared domain & data layers (2)
include(":domain")
include(":data")

// Isolated vertical feature modules (21)
include(":feature:authentication")
include(":feature:onboarding")
include(":feature:verification")
include(":feature:profile")
include(":feature:discovery")
include(":feature:matching")
include(":feature:social")
include(":feature:feed")
include(":feature:stories")
include(":feature:chat")
include(":feature:calls")
include(":feature:connection")
include(":feature:intelligence")
include(":feature:expenses")
include(":feature:gifts")
include(":feature:recommendations")
include(":feature:promises")
include(":feature:selfcare")
include(":feature:achievements")
include(":feature:settings")
include(":feature:safety")
include(":feature:support")
