// Project-level build.gradle.kts
plugins {
    id("com.android.application") version "8.2.1" apply false
    id("org.jetbrains.kotlin.android") version "1.9.22" apply false
}

buildscript {
    repositories {
        google()  // Make sure this repository is included
        mavenCentral()
    }
    dependencies {
        // Add this line to include the google services plugin
        classpath("com.google.gms:google-services:4.3.15") // Update if needed
    }
}
