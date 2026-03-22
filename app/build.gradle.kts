plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.hostelhub2"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.hostelhub2"
        minSdk = 21
        targetSdk = 34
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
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
    implementation("com.airbnb.android:lottie:6.4.1")
    implementation("com.github.denzcoskun:ImageSlideshow:0.1.2")
    implementation("com.loopj.android:android-async-http:1.4.11")
    implementation("com.android.volley:volley:1.2.1")
    implementation ("androidx.core:core:1.12.0")
    implementation("com.loopj.android:android-async-http:1.4.1")
    implementation("androidx.activity:activity:1.8.2")
    implementation("androidx.core:core-ktx:1.12.0")




}