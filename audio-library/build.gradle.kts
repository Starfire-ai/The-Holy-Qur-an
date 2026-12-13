plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }
android {
 namespace = "org.theholyquran.audiolibrary"
 compileSdk = 35
 defaultConfig { applicationId = "org.theholyquran.audiolibrary"; minSdk = 26; targetSdk = 35; versionCode = 3; versionName = "1.0.2" }
 compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
 kotlinOptions { jvmTarget = "17" }
 signingConfigs { create("release") { storeFile = rootProject.file("release-key.jks"); storePassword = providers.gradleProperty("releaseStorePassword").orNull; keyAlias = "holyquran-release"; keyPassword = providers.gradleProperty("releaseKeyPassword").orNull } }
 buildTypes { getByName("release") { signingConfig = signingConfigs.getByName("release"); isMinifyEnabled = false } }
 androidResources { noCompress += listOf("m4a", "mp3") }
}
