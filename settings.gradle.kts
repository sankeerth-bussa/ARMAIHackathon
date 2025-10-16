pluginManagement {
    repositories {
        // Ensure the Gradle Plugin Portal is checked first for plugin marker artifacts
        gradlePluginPortal()

        // Google's Maven repository (explicit URL helps in some network/proxy setups)
        maven {
            url = uri("https://dl.google.com/dl/android/maven2/")
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }

        // Public Maven Central
        mavenCentral()

        // Keep a generic google() alias as a fallback
        google()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "ARMHachathon"
include(":app")
