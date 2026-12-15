
plugins {
    id("com.android.application") version "8.10.1"
    id("org.jetbrains.kotlin.android") version "2.1.20"
}

android {
    namespace = "com.axiom.live"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.axiom.live"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0.0"
    }
}
