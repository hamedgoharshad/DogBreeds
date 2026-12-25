plugins {
    alias(libs.plugins.dogbreeds.jvm.library)
}

dependencies {
    api(libs.coroutines.core)
    api(libs.javax.inject)
}
