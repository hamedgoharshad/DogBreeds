plugins {
    alias(libs.plugins.dogbreeds.android.application)
    alias(libs.plugins.dogbreeds.android.compose)
    alias(libs.plugins.dogbreeds.hilt)
}

android {
    namespace = "com.hamed.platform.mobile"

    defaultConfig {
        applicationId = "com.hamed.task"
        versionCode = 2
        versionName = "2.0.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"))
        }
    }
}

// The only module that sees every layer, because Hilt wires them together here.
dependencies {
    implementation(projects.common.data)
    implementation(projects.common.presentation)
    implementation(projects.feature.bookmark.data)
    implementation(projects.feature.bookmark.domain)
    implementation(projects.feature.bookmark.presentation)
    implementation(projects.feature.breeds.data)
    implementation(projects.feature.breeds.domain)
    implementation(projects.feature.breeds.presentation)

    implementation(libs.activity.compose)
    implementation(libs.navigation.compose)
}
