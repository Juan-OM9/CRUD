plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    // Asegúrate de que esta versión coincida con tu Kotlin
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.tuempresa.gestionestudiantes"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.tuempresa.gestionestudiantes"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        compose = true
    }


    kotlinOptions {
        jvmTarget = "1.8"
    }
}

dependencies {
    // Jetpack Compose
    implementation(platform("androidx.compose:compose-bom:2024.02.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.activity:activity-compose:1.8.2")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")

    // Navegación
    implementation("androidx.navigation:navigation-compose:2.7.6")

    // Retrofit para llamadas HTTP
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    // Importante: Cambia a converter-kotlinx-serialization si usas esa
    // o mantén gson si prefieres Gson.
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")

    // Corrutinas
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")

    // Serialización JSON (si la usas en lugar de Gson)
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.0")

    // Core
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")
}