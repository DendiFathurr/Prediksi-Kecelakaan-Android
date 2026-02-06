plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.prediksikecelakaanaplikasi"

    // Harus 36 sesuai permintaan library AndroidX terbaru Anda
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.prediksikecelakaanaplikasi"

        // PERBAIKAN: Naikkan ke 23 karena library activity:1.12.2 memintanya
        minSdk = 23

        // Sesuaikan target agar aplikasi berjalan optimal di versi terbaru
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
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}