plugins {
    alias(libs.plugins.dogbreeds.android.library)
    alias(libs.plugins.dogbreeds.hilt)
}

android.namespace = "com.hamed.breeds.data"

dependencies {
    implementation(projects.common.data)
    implementation(projects.feature.breeds.domain)
    implementation(libs.moshi)
    ksp(libs.moshi.codegen)

    testImplementation(projects.common.testShared)
    testImplementation(libs.okhttp.mockwebserver)
    testImplementation(libs.retrofit.moshi)
}
