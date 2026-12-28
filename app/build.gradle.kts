import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.hilt)
    alias(libs.plugins.ksp)
}

// Release signing comes from the environment, keystore.properties, or local.properties.
// Nothing here falls back to the debug keystore, and no keystore is committed.
val releaseSigning = resolveReleaseSigning()

android {
    namespace = "com.qingyu.personalaios"
    compileSdk = 36
    defaultConfig {
        applicationId = "com.qingyu.personalaios"
        minSdk = 33
        targetSdk = 36
        versionCode = 115
        versionName = "0.19.83"
        testInstrumentationRunner = "com.qingyu.personalaios.VulkanRotationInstrumentation"
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
    testBuildType = providers.gradleProperty("doki.testBuildType").getOrElse("debug")
    signingConfigs {
        releaseSigning?.let { signing ->
            create("release") {
                storeFile = signing.storeFile
                storePassword = signing.storePassword
                keyAlias = signing.keyAlias
                keyPassword = signing.keyPassword
            }
        }
    }
    buildTypes {
        getByName("release") {
            isMinifyEnabled = true
            isShrinkResources = true
            releaseSigning?.let { signingConfig = signingConfigs.getByName("release") }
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

data class ReleaseSigning(
    val storeFile: java.io.File,
    val storePassword: String,
    val keyAlias: String,
    val keyPassword: String,
)

fun resolveReleaseSigning(): ReleaseSigning? {
    fun properties(path: String): Properties {
        val file = rootProject.file(path)
        val loaded = Properties()
        if (file.isFile) file.inputStream().use { loaded.load(it) }
        return loaded
    }
    fun bundle(source: String, values: Map<String, String?>): ReleaseSigning? {
        if (values.values.none { !it.isNullOrBlank() }) return null
        val missing = values.filterValues { it.isNullOrBlank() }.keys
        if (missing.isNotEmpty()) {
            error("Release signing from $source is incomplete. Missing ${missing.joinToString()}. See README.md.")
        }
        val storePath = values.getValue("storeFile")!!
        val store = rootProject.file(storePath)
        if (!store.isFile) error("Release keystore from $source was not found: ${store.path}")
        return ReleaseSigning(store, values.getValue("storePassword")!!, values.getValue("keyAlias")!!, values.getValue("keyPassword")!!)
    }
    val keystore = properties("keystore.properties")
    val local = properties("local.properties")
    return bundle("environment variables", mapOf(
        "storeFile" to System.getenv("DOKI_STORE_FILE"),
        "storePassword" to System.getenv("DOKI_STORE_PASSWORD"),
        "keyAlias" to System.getenv("DOKI_KEY_ALIAS"),
        "keyPassword" to System.getenv("DOKI_KEY_PASSWORD"),
    )) ?: bundle("keystore.properties", mapOf(
        "storeFile" to keystore.getProperty("storeFile"),
        "storePassword" to keystore.getProperty("storePassword"),
        "keyAlias" to keystore.getProperty("keyAlias"),
        "keyPassword" to keystore.getProperty("keyPassword"),
    )) ?: bundle("local.properties", mapOf(
        "storeFile" to local.getProperty("doki.storeFile"),
        "storePassword" to local.getProperty("doki.storePassword"),
        "keyAlias" to local.getProperty("doki.keyAlias"),
        "keyPassword" to local.getProperty("doki.keyPassword"),
    ))
}

