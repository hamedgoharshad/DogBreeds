pluginManagement {
    includeBuild("build-logic")
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

rootProject.name = "DogBreeds"

include(":platform:mobile")

include(":common:domain")
include(":common:data")
include(":common:presentation")
include(":common:test-shared")

include(":feature:breeds:domain")
include(":feature:breeds:data")
include(":feature:breeds:presentation")

include(":feature:bookmark:domain")
include(":feature:bookmark:data")
include(":feature:bookmark:presentation")
