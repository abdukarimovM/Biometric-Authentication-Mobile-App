plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android") version "2.0.21"
    alias(libs.plugins.kotlin.compose) // 🔥 bu Merak
}

android {
    namespace = "com.example.biometricauthdemo"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.biometricauthdemo"
        minSdk = 21
        //noinspection OldTargetApi
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    buildFeatures {
        viewBinding = true
        compose = true
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

}

dependencies {

    // Android restitutional
    implementation(libs.androidx.core.ktx.v1160)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.constraintlayout)

    implementation(libs.ui)
    implementation(libs.material3)
    implementation(libs.androidx.activity.compose.v1101)
    implementation(libs.ui.tooling.preview)
    debugImplementation(libs.ui.tooling)

    // Biometric
    implementation(libs.androidx.biometric)
    implementation(libs.androidx.ui.graphics.android)
    implementation(libs.androidx.foundation.android)
    implementation(libs.androidx.material3.android)

    implementation("androidx.cardview:cardview:1.0.0")

}
