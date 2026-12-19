pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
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

rootProject.name = "SnapKYC"
include(":app")
include(":core")
include(":feature-face")
include(":feature-scan")

project(":core").projectDir = file("snapkyc.core")
project(":feature-face").projectDir = file("snapkyc.feature-face")
project(":feature-scan").projectDir = file("snapkyc.feature-scan")
