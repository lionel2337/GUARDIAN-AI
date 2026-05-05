plugins {
    id("com.android.application")
    id("kotlin-android")
    id("dev.flutter.flutter-gradle-plugin")
}

android {
    namespace = "com.guardians.ai"
    compileSdk = flutter.compileSdkVersion
    ndkVersion = flutter.ndkVersion

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        // Syntaxe simplifiée obligatoire pour Kotlin 2.x
        jvmTarget = "17"
    }

    defaultConfig {
        applicationId = "com.guardians.ai"
        minSdk = 24
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    androidResources {
        // Indispensable pour que votre modèle d'IA (TFLite) soit chargé
        noCompress += listOf("tflite", "lite")
    }

    buildTypes {
        release {
            // SYNTAXE CRITIQUE : 'is' est obligatoire en Kotlin DSL récent
            isMinifyEnabled = false
            isShrinkResources = false
            signingConfig = signingConfigs.getByName("debug")
        }
        debug {
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}

flutter {
    source = "../.."
}
