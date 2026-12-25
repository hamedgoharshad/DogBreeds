plugins {
    `kotlin-dsl`
}

kotlin {
    jvmToolchain(17)
}

dependencies {
    compileOnly(libs.android.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)
}

gradlePlugin {
    plugins {
        fun convention(id: String, implementation: String) = register(implementation) {
            this.id = "dogbreeds.$id"
            implementationClass = implementation
        }
        convention("android.application", "AndroidApplicationPlugin")
        convention("android.library", "AndroidLibraryPlugin")
        convention("android.compose", "AndroidComposePlugin")
        convention("hilt", "HiltPlugin")
        convention("jvm.library", "JvmLibraryPlugin")
    }
}
