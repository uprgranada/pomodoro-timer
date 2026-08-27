pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "CERTISTEP"

include(":app")
include(":core:model")
include(":core:common")
include(":core:database")
include(":core:ui")
include(":feature:home")
include(":feature:grammar")
include(":feature:vocabulary")
include(":feature:mistakes")
include(":feature:games")
include(":feature:reading")
include(":feature:writing")
include(":feature:speaking")
include(":feature:listening")
include(":feature:mockexam")
include(":feature:studyplan")
include(":feature:achievements")
include(":feature:statistics")
