//plugins {
//    alias(libs.plugins.androidApplication)
//    alias(libs.plugins.kotlinAndroid)
//    alias(libs.plugins.kotlinParcelize)
//    alias(libs.plugins.composeCompiler)
//    alias(libs.plugins.kotlinSerialization)
//    alias(libs.plugins.ksp)
//}
//
//android {
//    namespace = "com.example.mycookbook"
//    compileSdk = 35
//
//    defaultConfig {
//        applicationId = "com.example.mycookbook"
//        minSdk = 24
//        targetSdk = 35
//        versionCode = 1
//        versionName = "1.0"
//
//        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
//        vectorDrawables {
//            useSupportLibrary = true
//        }
//    }
//
//    buildTypes {
//        release {
//            isMinifyEnabled = false
//            proguardFiles(
//                getDefaultProguardFile("proguard-android-optimize.txt"),
//                "proguard-rules.pro"
//            )
//        }
//    }
//    compileOptions {
//        sourceCompatibility = JavaVersion.VERSION_1_8
//        targetCompatibility = JavaVersion.VERSION_1_8
//    }
//    kotlinOptions {
//        jvmTarget = "1.8"
//    }
//    buildFeatures {
//        compose = true
//    }
//    composeOptions {
//        kotlinCompilerExtensionVersion = "1.5.1"
//    }
//    packaging {
//        resources {
//            excludes += "/META-INF/{AL2.0,LGPL2.1}"
//        }
//    }
//}
//
//dependencies {
//    implementation(project(":shared"))
//    implementation(libs.androidx.core.ktx)
//    implementation(libs.androidx.lifecycle.runtime.ktx)
//    implementation(libs.androidx.activity.compose)
//    implementation(platform(libs.androidx.compose.bom))
//    implementation(libs.androidx.ui)
//    implementation(libs.androidx.ui.graphics)
//    implementation(libs.androidx.ui.tooling.preview)
//    implementation(libs.androidx.material3)
//    implementation(libs.androidx.ui.text.google.fonts)
//    testImplementation(libs.junit)
//    androidTestImplementation(libs.androidx.junit)
//    androidTestImplementation(libs.androidx.espresso.core)
//    androidTestImplementation(platform(libs.androidx.compose.bom))
//    androidTestImplementation(libs.androidx.ui.test.junit4)
//    debugImplementation(libs.androidx.ui.tooling)
//    debugImplementation(libs.androidx.ui.test.manifest)
//
//    //media3 dependencies
//    implementation(libs.androidx.media3.common.ktx)
//    implementation(libs.androidx.media3.exoplayer)
//    implementation(libs.androidx.media3.ui)
//
//    implementation(libs.material.icons.extended)
//
//    //navigation compose
//    implementation(libs.navigation.compose)
//    //kotlinx serialization
//    implementation(libs.kotlinx.serialization.json)
//    //preference datastore
//    implementation(libs.androidx.datastore.preferences)
//    //lottie animation
//    implementation(libs.lottie.compose)
//    //splash screen
//    implementation(libs.splash.screen)
//    //koin
//    implementation(libs.koin.androidx.compose)
//    implementation(libs.koin.android)
//    implementation(libs.koin.core)
//    //room
//    implementation(libs.room.runtime)
//    ksp(libs.room.compiler)
//    implementation(libs.room.ktx)
//    implementation(libs.okhttp)
//    implementation(libs.okhttp.logging.interceptor)
//    implementation(libs.bundles.ktor)
//    implementation(libs.gson)
//
//    implementation(libs.coil)
//}