plugins { id("com.android.application") }
android {
 namespace = "com.universidad.ciclodevidademo"
 compileSdk { version = release(37) }
 defaultConfig { applicationId = "com.universidad.ciclodevidademo"; minSdk = 29; targetSdk = 37; versionCode = 1; versionName = "1.0" }
 compileOptions { sourceCompatibility = JavaVersion.VERSION_11; targetCompatibility = JavaVersion.VERSION_11 }
 
}
dependencies {
 implementation("androidx.core:core-ktx:1.19.1")
 implementation("androidx.appcompat:appcompat:1.6.1")
 implementation("com.google.android.material:material:1.13.0")
 implementation("androidx.activity:activity:1.13.0")
 implementation("androidx.constraintlayout:constraintlayout:2.1.4")
 testImplementation("junit:junit:4.13.2")
 
}

dependencies {
 androidTestImplementation("androidx.test.ext:junit:1.3.0")
 androidTestImplementation("androidx.test.espresso:espresso-core:3.7.0")
}
android { defaultConfig { testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner" } }
