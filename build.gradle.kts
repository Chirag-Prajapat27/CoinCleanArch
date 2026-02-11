// Top-level build file where you can add configuration options common to all sub-projects/modules.
//buildscript {
////    val kotlin_version by extra("1.9.10")
//    dependencies {
//        classpath("com.google.dagger:hilt-android-gradle-plugin:2.56")
//        // NOTE: Do not place your application dependencies here; they belong
//        // in the individual module build.gradle files
////        classpath("org.jetbrains.kotlin.plugin.compose:org.jetbrains.kotlin.plugin.compose.gradle.plugin:2.0.21")
//    }
//    repositories {
//        mavenCentral()
//    }
//}


plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    // KSP for Kotlin 2.0.x
    id("com.google.devtools.ksp") version "2.0.21-1.0.25" apply false

    // Hilt
    id("com.google.dagger.hilt.android") version "2.51.1" apply false
}