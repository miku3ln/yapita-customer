import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
}

kotlin {

    // ==========================================
    // IOS TARGETS
    // ==========================================

    iosArm64()
    iosSimulatorArm64()

    // ==========================================
    // ANDROID TARGET
    // ==========================================

    android {

        namespace = "com.yapita.designsystem"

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
    }

    // ==========================================
    // DEPENDENCIES
    // ==========================================

    sourceSets {

        androidMain.dependencies {

            implementation(libs.compose.uiToolingPreview)

            implementation(libs.compose.uiTooling)
        }

        commonMain.dependencies {

            // COMPOSE

            implementation(libs.compose.runtime)

            implementation(libs.compose.foundation)

            implementation(libs.compose.material3)

            implementation(libs.compose.ui)

            // RESOURCES

            implementation(libs.compose.components.resources)

            // PREVIEWS

            implementation(libs.compose.uiToolingPreview)
        }

        commonTest.dependencies {

            implementation(libs.kotlin.test)
        }
    }
}

dependencies {

    androidRuntimeClasspath(libs.compose.uiTooling)
}