plugins {
    id("com.android.library")
}

android {
    namespace = "com.nuvio.vpn.android"
    compileSdk = 36
    defaultConfig {
        minSdk = 24
        consumerProguardFiles("consumer-rules.pro")
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}

dependencies {
    implementation(project(":vpn-core"))
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    compileOnly("androidx.media3:media3-datasource:1.8.0")
}
