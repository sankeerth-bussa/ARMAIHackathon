plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.armhachathon"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.armhachathon"
        minSdk = 34
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
        sourceCompatibility = JavaVersion.toVersion(21)
        targetCompatibility = JavaVersion.toVersion(21)
    }
}

// Kotlin Gradle Plugin: request a Kotlin JVM toolchain for JVM 11 (preferred over kotlinOptions).
kotlin {
    jvmToolchain(21)
}

dependencies {
    // Use the Compose BOM from the version catalog to align versions
    implementation(platform(libs.androidx.compose.bom))

    // Activity artifacts (from version catalog)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.activity.ktx)

    // Activity Compose
    implementation(libs.androidx.activity.compose)

    // Compose UI libs (versions provided by BOM / version catalog)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.runtime)

    debugImplementation(libs.androidx.compose.ui.tooling)

    // Testing (use version catalog aliases)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}
