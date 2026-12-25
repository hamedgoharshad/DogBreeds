plugins {
    alias(libs.plugins.dogbreeds.android.library)
    alias(libs.plugins.dogbreeds.hilt)
}

android {
    namespace = "com.hamed.common.data"
    buildFeatures.buildConfig = true
}

ksp {
    arg("room.schemaLocation", "$projectDir/schemas")
}

dependencies {
    api(projects.common.domain)
    api(libs.retrofit)
    api(libs.room.runtime)
    implementation(libs.coroutines.android)
    implementation(libs.moshi)
    implementation(libs.okhttp)
    implementation(libs.okhttp.logging)
    implementation(libs.retrofit.moshi)
    implementation(libs.room.ktx)
    ksp(libs.room.compiler)

    testImplementation(projects.common.testShared)
    testImplementation(libs.androidx.test.core)
    testImplementation(libs.robolectric)
}
