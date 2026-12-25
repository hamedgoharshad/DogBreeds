plugins {
    alias(libs.plugins.dogbreeds.android.library)
    alias(libs.plugins.dogbreeds.android.compose)
}

android.namespace = "com.hamed.common.presentation"

dependencies {
    implementation(projects.common.domain)
    implementation(libs.coil.compose)
    implementation(libs.compose.material.icons)
}
