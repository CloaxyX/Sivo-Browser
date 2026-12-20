plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.aurora.browser"
    compileSdk = 34

    defaultConfig {
        applicationId = "io.github.cloaxyx.sivo"
        minSdk = 26
        targetSdk = 34
        versionCode = 501
        versionName = "0.5.1"
    }
    signingConfigs {
        create("release") {
            val ks = System.getenv("SIVO_KEYSTORE_PATH")
            if (ks != null) {
                storeFile = file(ks)
                storePassword = System.getenv("SIVO_KEYSTORE_PASSWORD")
                keyAlias = System.getenv("SIVO_KEY_ALIAS")
                keyPassword = System.getenv("SIVO_KEY_PASSWORD")
            }
        }
    }
    buildTypes {
        release {
            isMinifyEnabled = false
            // Release всегда подписывается ключом разработчика, запасного debug-ключа нет
            signingConfig = signingConfigs.getByName("release")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
    buildFeatures { compose = true }
    composeOptions { kotlinCompilerExtensionVersion = "1.5.14" }
}

dependencies {
    implementation(platform("androidx.compose:compose-bom:2024.09.00"))
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.activity:activity-compose:1.9.2")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.animation:animation")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")
    implementation("com.google.android.material:material:1.12.0")
    implementation("androidx.webkit:webkit:1.11.0")
    implementation("com.google.zxing:core:3.5.3")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("com.google.mlkit:translate:17.0.3")
    implementation("com.google.mlkit:language-id:17.0.6")
    testImplementation("junit:junit:4.13.2")
}

// Release-сборка без ключа разработчика считается ошибкой
gradle.taskGraph.whenReady {
    val wantsRelease = allTasks.any { it.name == "assembleRelease" || it.name == "bundleRelease" }
    if (wantsRelease && System.getenv("SIVO_KEYSTORE_PATH") == null) {
        throw GradleException("Release-сборка требует ключ подписи: задайте SIVO_KEYSTORE_PATH и пароли")
    }
}
