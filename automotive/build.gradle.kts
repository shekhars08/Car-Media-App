plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.example.carmediaapp"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.carmediaapp"
        minSdk = 28
        targetSdk = 35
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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {
    val carAppVersion = "1.4.0"
    val mediaVersion = "1.7.0"

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)


    implementation("androidx.car.app:app:$carAppVersion")
    implementation("androidx.car.app:app-projected:$carAppVersion")
    implementation("androidx.media:media:$mediaVersion")
    implementation("androidx.media2:media2-session:1.3.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.0")
}
