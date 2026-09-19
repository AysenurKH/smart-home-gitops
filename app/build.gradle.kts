import java.util.Properties
import java.io.FileInputStream

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

/*
    Copy-pasted. It allows gradle to go get the token from local.prop
 */
val localProperties = Properties()
val localPropertiesFile = rootProject.file("local.properties")

if (localPropertiesFile.exists()) {
    localProperties.load(FileInputStream(localPropertiesFile))
}

val githubToken = localProperties.getProperty("GITHUB_TOKEN")

android {
    namespace = "com.example.lab1"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.lab1"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        /*
            This creates a generated BuildConfig.GITHUB_TOKEN containing the token.
            We use the token later on in the Request handler class.
         */
        buildConfigField(
            "String",
            "GITHUB_TOKEN",
            "\"$githubToken\""
        )
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
        // adding this allows us to make gradle read the ghtoken from local.properties
        buildConfig = true
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.9.3")
    // to communicate with github api:
    implementation("com.squareup.retrofit2:retrofit:3.0.0")
    // to convert json sent by github to kotlin obj:
    implementation("com.squareup.retrofit2:converter-gson:3.0.0")
    //okhttp dependency
    implementation("com.squareup.okhttp3:okhttp:5.1.0")
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
}