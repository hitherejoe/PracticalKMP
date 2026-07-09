plugins {
    alias(libs.plugins.androidLibrary)
    alias(libs.plugins.compose.compiler)
}

android {
    namespace = "academy.droid.android_authentication"
    compileSdk = 37

    defaultConfig {
        minSdk = 24
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_19
        targetCompatibility = JavaVersion.VERSION_19
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(project(":android:design"))
    implementation(project(":sharedLogic"))
    implementation(libs.androidx.ui)
    implementation(libs.material)
    implementation(libs.androidx.material.icons.extended)
    implementation(libs.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.material.v1110)
    debugImplementation(libs.compose.ui.tooling)
    testImplementation("junit:junit:4.13.2")

    implementation(libs.koin.core.v350)
    implementation(libs.koin.android)
    implementation(libs.koin.androidx.compose)
}