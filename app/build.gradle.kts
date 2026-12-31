plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.hilt)
    alias(libs.plugins.ksp)
}

fun signingCredential(name: String): String? {
    val fromEnv = System.getenv(name)?.trim().orEmpty()
    if (fromEnv.isNotEmpty()) return fromEnv
    val fromProperty = (findProperty(name) as? String)?.trim().orEmpty()
    return fromProperty.ifEmpty { null }
}

val dokiKeystorePath = signingCredential("DOKI_KEYSTORE_PATH")
val dokiKeystorePassword = signingCredential("DOKI_KEYSTORE_PASSWORD")
val dokiKeyAlias = signingCredential("DOKI_KEY_ALIAS")
val dokiKeyPassword = signingCredential("DOKI_KEY_PASSWORD")
val dokiKeystoreFile = dokiKeystorePath?.let { file(it) }
val hasReleaseSigning =
    !dokiKeystorePath.isNullOrBlank() &&
        !dokiKeystorePassword.isNullOrBlank() &&
        !dokiKeyAlias.isNullOrBlank() &&
        !dokiKeyPassword.isNullOrBlank() &&
        dokiKeystoreFile?.isFile == true

android {
    namespace = "com.qingyu.personalaios"
    compileSdk = 36
    defaultConfig {
        applicationId = "com.qingyu.personalaios"
        minSdk = 33
        targetSdk = 36
        versionCode = 116
        versionName = "1.0"
        testInstrumentationRunner = "com.qingyu.personalaios.VulkanRotationInstrumentation"
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
    testBuildType = providers.gradleProperty("doki.testBuildType").getOrElse("debug")
    signingConfigs {
        if (hasReleaseSigning) {
            create("release") {
                storeFile = dokiKeystoreFile
                storePassword = dokiKeystorePassword
                keyAlias = dokiKeyAlias
                keyPassword = dokiKeyPassword
            }
        }
    }
    buildTypes {
        getByName("release") {
            isMinifyEnabled = true
            isShrinkResources = true
            signingConfig = if (hasReleaseSigning) {
                signingConfigs.getByName("release")
            } else {
                signingConfigs.getByName("debug")
            }
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"),"proguard-rules.pro")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

}
dependencies {
    implementation(project(":domain"))
    implementation(project(":core:theme"))
    implementation(project(":core:weather"))
    implementation(project(":core:glass"))
    implementation(libs.compose.animation)
    implementation(project(":data:weather"))
    implementation(project(":data:device"))
    implementation(project(":data:local"))
    implementation(project(":core:ui"))
    implementation(project(":core:shape"))
    implementation(project(":feature:today"))
    implementation(project(":feature:diary"))
    implementation(project(":feature:me"))
    implementation(platform(libs.compose.bom))
    implementation(libs.compose.ui)
    implementation(libs.compose.foundation)
    implementation(libs.androidx.core)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.navigation)
    implementation(libs.androidx.lifecycle.runtime)
    implementation(libs.androidx.lifecycle.viewmodel)
    implementation(libs.coroutines.android)
    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)
    debugImplementation(libs.compose.tooling)
    testImplementation(libs.junit)
    androidTestImplementation(libs.room.runtime)
    androidTestImplementation(libs.room.ktx)
}

kotlin { compilerOptions { jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17) } }
