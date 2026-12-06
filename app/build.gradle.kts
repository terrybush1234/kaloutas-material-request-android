import java.io.FileInputStream
import java.util.Properties

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

// Release signing comes from keystore.properties, which is gitignored and
// never committed. Generate your own keystore locally (Android Studio:
// Build > Generate Signed Bundle / APK > Create new...) and fill in
// keystore.properties from keystore.properties.template — see README.md.
val keystorePropertiesFile = rootProject.file("keystore.properties")
val keystoreProperties = Properties()
if (keystorePropertiesFile.exists()) {
    keystoreProperties.load(FileInputStream(keystorePropertiesFile))
}

android {
    namespace = "com.kaloutas.materialrequest"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.kaloutas.materialrequest"
        minSdk = 24
        targetSdk = 36
        versionCode = 84
        versionName = "1.3"

        // The live JobLink app (on Firestore since 12/06/2026). The DEV test copy, for a test build:
        // https://script.google.com/macros/s/AKfycbzWkt82aysxjyTsJklidhPqvkQJLXx1Vk3vcQRU1Ft79vV2JScVtbgn2lyIPwcBS9B6/exec
        buildConfigField(
            "String",
            "WEB_APP_URL",
            "\"https://script.google.com/macros/s/AKfycbzPdc_a8zBjH8Oot0ojs8nW0rmPZhlNZvKjgPI1evt8ZJYfz6rZ2A6FJcXS1Y1Qp9f0GA/exec\""
        )
    }

    signingConfigs {
        create("release") {
            if (keystorePropertiesFile.exists()) {
                storeFile = file(keystoreProperties["storeFile"] as String)
                storePassword = keystoreProperties["storePassword"] as String
                keyAlias = keystoreProperties["keyAlias"] as String
                keyPassword = keystoreProperties["keyPassword"] as String
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            if (keystorePropertiesFile.exists()) {
                signingConfig = signingConfigs.getByName("release")
            }
        }
    }

    buildFeatures {
        buildConfig = true
        viewBinding = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.activity:activity-ktx:1.9.2")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.swiperefreshlayout:swiperefreshlayout:1.1.0")

    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.2.1")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.6.1")
}
