import com.android.build.api.dsl.LibraryExtension
import com.android.build.api.variant.LibraryAndroidComponentsExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

class AndroidLibraryPlugin : Plugin<Project> {
    override fun apply(target: Project): Unit = with(target) {
        pluginManager.apply("com.android.library")
        pluginManager.apply("org.jetbrains.kotlin.android")
        extensions.configure<LibraryExtension> { configureAndroid(this) }
        extensions.configure<LibraryAndroidComponentsExtension> {
            // Compose tests need the debug-only test manifest, and running everything twice adds nothing.
            beforeVariants(selector().withBuildType("release")) { it.enableUnitTest = false }
        }
    }
}
