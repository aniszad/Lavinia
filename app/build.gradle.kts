plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.google.services)
    id("com.google.dagger.hilt.android") // Hilt plugin
    id("com.google.devtools.ksp") // KSP plugin
    //id("org.jetbrains.kotlin.plugin.compose") version "2.0.21"
    alias(libs.plugins.compose.compiler)
}

android {
    namespace = "com.az.lavinia"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.az.lavinia"
        minSdk = 28
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.1"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    implementation(libs.androidx.material.icons.extended)

    // Constraint Layout
    implementation(libs.androidx.constraintlayout.compose)

    // Added Libs
    implementation(libs.coil.compose) // For image loading

    implementation(libs.firebase.bom.v3274)

    // Example Firebase libraries (without version)
    implementation (libs.firebase.firestore)
    implementation (libs.firebase.storage)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.firebase.auth)

    // Hilt
    ksp(libs.hilt.compiler)
    implementation(libs.hilt.android)
    implementation(libs.androidx.hilt.navigation.compose)

    // Retrofit
    // Retrofit
    implementation(libs.retrofit.v290)
    implementation (libs.converter.gson)
    implementation (libs.androidx.material)
    implementation (libs.androidx.runtime.livedata)
    implementation (libs.androidx.lifecycle.runtime.ktx)
    implementation (libs.androidx.lifecycle.viewmodel.compose)


    implementation(platform(libs.firebase.bom))
    implementation(libs.androidx.navigation.compose)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
}