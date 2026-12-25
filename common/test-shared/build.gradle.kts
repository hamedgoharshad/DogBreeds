plugins {
    alias(libs.plugins.dogbreeds.jvm.library)
}

// Test helpers. Only ever used through testImplementation.
dependencies {
    api(libs.coroutines.test)
    api(libs.junit)
    api(libs.turbine)
}
