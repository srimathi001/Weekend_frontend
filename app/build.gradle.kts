plugins {
    alias(libs.plugins.android.application)
    // The Google Services plugin is correctly applied
    id("com.google.gms.google-services")
    // CORRECTED: Fixed the typo in the plugin alias below
    alias(libs.plugins.firebase.crashlytics)
}

android {
    namespace = "com.example.weekend"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.weekend"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildFeatures {
        viewBinding = true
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
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    // Core AndroidX and testing dependencies
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    implementation(libs.credentials)
    implementation(libs.credentials.play.services.auth)
    implementation(libs.googleid)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    // --- Firebase ---
    // UPDATED: Using the latest stable Firebase Bill of Materials
    implementation(platform("com.google.firebase:firebase-bom:33.1.0"))
    implementation("com.google.firebase:firebase-auth")
    implementation("com.google.firebase:firebase-firestore")
    implementation("com.google.firebase:firebase-crashlytics")
    implementation("com.google.firebase:firebase-analytics")

    // --- ADDED: Required for Google Sign-In ---
    implementation("com.google.android.gms:play-services-auth:21.2.0")

    // --- ADDED: Volley for Networking ---
    // This library is needed to communicate with your PHP backend
    implementation("com.android.volley:volley:1.2.1")

    // --- CameraX and required concurrent library ---
    val cameraxVersion = "1.3.3" // Or the latest stable version
    implementation("androidx.camera:camera-core:$cameraxVersion")
    implementation("androidx.camera:camera-camera2:$cameraxVersion")
    // CORRECTED: Fixed the typo in the variable name below
    implementation("androidx.camera:camera-lifecycle:$cameraxVersion")
    implementation("androidx.camera:camera-view:$cameraxVersion")
    implementation("androidx.camera:camera-video:$cameraxVersion")
    implementation("androidx.camera:camera-extensions:$cameraxVersion")
    implementation("androidx.concurrent:concurrent-futures:1.1.0")

    // --- Glide for image loading ---
    implementation("com.github.bumptech.glide:glide:4.16.0")

    // --- MPAndroidChart for charts ---
    implementation("com.github.PhilJay:MPAndroidChart:v3.1.0")
}

