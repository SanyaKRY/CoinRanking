plugins {
	id("com.android.library")
	kotlin("android")
}

android {
	namespace = "com.example.multimodulecomposeapp.feature.profile"
	compileSdk = 34

	defaultConfig {
		minSdk = 24
	}

	buildFeatures {
		compose = true
	}
	composeOptions {
		kotlinCompilerExtensionVersion = "1.5.15"
	}
	kotlinOptions {
		jvmTarget = "17"
	}
	compileOptions {
		sourceCompatibility = JavaVersion.VERSION_17
		targetCompatibility = JavaVersion.VERSION_17
	}
}

dependencies {
	val composeBom = platform("androidx.compose:compose-bom:2024.10.01")
	implementation(composeBom)
	androidTestImplementation(composeBom)

	implementation("androidx.compose.ui:ui")
	implementation("androidx.compose.material3:material3")
}