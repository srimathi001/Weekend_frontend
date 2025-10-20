// Top-level build file
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    // ADDED: Declare the Firebase Crashlytics plugin
    alias(libs.plugins.firebase.crashlytics) apply false
    id("com.google.gms.google-services") version "4.4.1" apply false
}