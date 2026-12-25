plugins {
    alias(libs.plugins.dogbreeds.android.library)
    alias(libs.plugins.dogbreeds.hilt)
}

android.namespace = "com.hamed.bookmark.data"

dependencies {
    implementation(projects.common.data)
    implementation(projects.feature.bookmark.domain)
}
