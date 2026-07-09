plugins {
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.kotlinx.serialization)
}

android {
    namespace = "academy.droid.jrnl.android"
    compileSdk = 37
    defaultConfig {
        applicationId = "academy.droid.jrnl.android"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
    buildFeatures {
        compose = true
    }

    packagingOptions {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
            excludes += "META-INF/versions/9/previous-compilation-data.bin"
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
}
dependencies {
    implementation(project(":android:authentication"))
    implementation(project(":android:composer"))
    implementation(project(":android:dashboard"))
    implementation(project(":android:design"))
    implementation(project(":android:entries"))
    implementation(project(":android:settings"))
    implementation(project(":sharedLogic"))
    implementation(libs.androidx.ui)
    implementation(libs.compose.ui.tooling)
    implementation(libs.androidx.foundation)
    implementation(libs.material)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.navigation3.runtime)
    implementation(libs.androidx.navigation3.ui)
    implementation(libs.kotlinx.serialization.core)
    implementation(libs.koin.core.v350)
    implementation(libs.koin.android)
    implementation(libs.koin.androidx.compose)
}
