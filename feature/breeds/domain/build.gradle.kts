plugins {
    alias(libs.plugins.dogbreeds.jvm.library)
}

dependencies {
    api(projects.common.domain)
    testImplementation(projects.common.testShared)
}
