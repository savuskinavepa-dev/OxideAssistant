plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.example.oxideassistant"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.oxideassistant"
        minSdk = 23
        targetSdk = 34
        versionCode = 2
        versionName = "2.0"
    }
}

