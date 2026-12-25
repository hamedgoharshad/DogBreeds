plugins {
    alias(libs.plugins.dogbreeds.android.library)
    alias(libs.plugins.dogbreeds.android.compose)
    alias(libs.plugins.dogbreeds.hilt)
}

android.namespace = "com.hamed.breeds.presentation"

dependencies {
    implementation(projects.common.domain)
    implementation(projects.common.presentation)
    implementation(projects.feature.bookmark.domain)
    implementation(projects.feature.breeds.domain)
    implementation(libs.compose.material.icons)
    implementation(libs.hilt.navigation.compose)
    implementation(libs.lifecycle.runtime.compose)
    implementation(libs.lifecycle.viewmodel)
    implementation(libs.lifecycle.viewmodel.savedstate)
    implementation(libs.navigation.compose)

    testImplementation(projects.common.testShared)
    testImplementation(libs.compose.ui.test.junit4)
    testImplementation(libs.robolectric)
    debugImplementation(libs.compose.ui.test.manifest)
}
