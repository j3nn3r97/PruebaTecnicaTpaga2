plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.pruebatecnicatpaga"
    compileSdk {
        version = release(37) {
            minorApiLevel = 1
        }

        buildFeatures {
            viewBinding = true
        }
    }

    defaultConfig {
        applicationId = "com.example.pruebatecnicatpaga"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
}

dependencies {
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    // ViewModel
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.9.2")
// LiveData
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.9.2")
// Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.10.2")
// Retrofit
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
// Gson
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")
// RecyclerView
    implementation("androidx.recyclerview:recyclerview:1.4.0")
// Material
    implementation("com.google.android.material:material:1.13.0")

    implementation("androidx.swiperefreshlayout:swiperefreshlayout:1.1.0")

}
