plugins {
    id("com.android.application")
}

android {
    namespace = "fr.marc.antialicia"
    compileSdk = 36

    defaultConfig {
        applicationId = "fr.marc.antialicia"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }

    val signingKeystore = rootProject.file("keystore.jks")
    val signingFromEnv = !System.getenv("SIGNING_KEYSTORE_BASE64").isNullOrBlank() &&
            !System.getenv("SIGNING_KEYSTORE_PASSWORD").isNullOrBlank() &&
            !System.getenv("SIGNING_KEY_ALIAS").isNullOrBlank() &&
            !System.getenv("SIGNING_KEY_PASSWORD").isNullOrBlank()

    signingConfigs {
        if (signingFromEnv) {
            create("ci") {
                storeFile = signingKeystore
                storePassword = System.getenv("SIGNING_KEYSTORE_PASSWORD")
                keyAlias = System.getenv("SIGNING_KEY_ALIAS")
                keyPassword = System.getenv("SIGNING_KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            signingConfig = if (signingFromEnv) {
                signingConfigs.getByName("ci")
            } else {
                signingConfigs.getByName("debug")
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
