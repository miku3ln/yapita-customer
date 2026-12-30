
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
}

kotlin {

    // ==========================================
    // IOS CONFIGURATION
    // ==========================================

    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->

        iosTarget.binaries.framework {
            baseName = "Shared"
            isStatic = true
        }
    }

    // ==========================================
    // ANDROID CONFIGURATION
    // ==========================================

    android {

        namespace = "com.yapita.customer.shared"

        compileSdk = libs.versions.android.compileSdk.get().toInt()

        minSdk = libs.versions.android.minSdk.get().toInt()

        compilerOptions {
            jvmTarget = JvmTarget.JVM_11
        }

        androidResources {
            enable = true
        }

        withHostTest {
            isIncludeAndroidResources = true
        }

        withDeviceTestBuilder {
            sourceSetTreeName = "test"
        }.configure {
            instrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        }
    }

    // ==========================================
    // SOURCE SETS
    // ==========================================

    sourceSets {

        // ANDROID DEPENDENCIES

        androidMain.dependencies {

            implementation(libs.compose.uiToolingPreview)
            implementation(libs.compose.uiTooling)
        }

        // SHARED DEPENDENCIES - ANDROID / IOS

        commonMain.dependencies {

            // ==================================
            // YAPITA - CORE MODULES
            // ==================================

            implementation(project(":core:designsystem"))

            // FUTURE CORE MODULES

            // implementation(project(":core:network"))
            // implementation(project(":core:common"))

            // ==================================
            // YAPITA - FEATURE MODULES
            // ==================================

            // implementation(project(":features:authentication"))
            // implementation(project(":features:account"))

            // ==================================
            // COMPOSE MULTIPLATFORM
            // ==================================

            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
            implementation(libs.compose.ui)
            implementation(libs.compose.components.resources)
            implementation(libs.compose.uiToolingPreview)

            // ==================================
            // LIFECYCLE - MVVM
            // ==================================

            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)
        }

        // COMMON TESTS

        commonTest.dependencies {

            implementation(libs.kotlin.test)
        }

        // ANDROID DEVICE TESTS

        getByName("androidDeviceTest").dependencies {

            implementation(libs.androidx.testRunner)
        }
    }
}

// ==========================================
// RUNTIME DEPENDENCIES
// ==========================================

dependencies {

    androidRuntimeClasspath(libs.compose.uiTooling)
}
