plugins {
    id("com.google.gms.google-services")
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.crowdsense"

    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.example.crowdsense"
        minSdk = 24
        targetSdk = 36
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

    // =========================
    // Firebase
    // =========================

    implementation(platform("com.google.firebase:firebase-bom:34.2.0"))

    implementation("com.google.firebase:firebase-auth")
    implementation("com.google.firebase:firebase-database")
    implementation("com.google.firebase:firebase-firestore")


    // =========================
    // OpenStreetMap
    // =========================

    implementation("org.osmdroid:osmdroid-android:6.1.20")


    // =========================
    // Location
    // =========================

    implementation("com.google.android.gms:play-services-location:21.3.0")


    // =========================
    // Preference
    // =========================

    implementation("androidx.preference:preference:1.2.1")


    // =========================
    // RecyclerView
    // =========================

    implementation("androidx.recyclerview:recyclerview:1.3.2")


    // =========================
    // Glide
    // =========================

    implementation("com.github.bumptech.glide:glide:4.16.0")
    annotationProcessor("com.github.bumptech.glide:compiler:4.16.0")


    // =========================
    // AndroidX / Material
    // =========================

    implementation(libs.activity.ktx)
    implementation(libs.appcompat)
    implementation(libs.constraintlayout)
    implementation(libs.material)

    implementation(libs.navigation.fragment.ktx)
    implementation(libs.navigation.ui.ktx)


    // =========================
    // Testing
    // =========================

    testImplementation(libs.junit)

    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(libs.ext.junit)
}