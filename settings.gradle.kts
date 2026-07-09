pluginManagement {
    repositories {
        gradlePluginPortal()
        google()
    }

    plugins {
        val kotlinVersion = extra["kotlin.version"] as String
        val agpVersion = "9.1.1"

        kotlin("multiplatform").version(kotlinVersion)
        kotlin("plugin.serialization").version(kotlinVersion)
        id("com.android.base").version(agpVersion)
        id("com.android.application").version(agpVersion)
        id("com.android.library").version(agpVersion)
        id("com.android.kotlin.multiplatform.library").version(agpVersion)
        id("dev.mokkery") version "3.4.2"
    }
}
dependencyResolutionManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
    }
}

rootProject.name = "jrnlkm"
include(":androidApp")
include(":android:authentication")
include(":android:entries")
include(":android:dashboard")
include(":android:composer")
include(":android:design")
include(":android:settings")
include(":sharedLogic")
include(":firebase")