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
        maven {
//            url = uri("https://artifactory-external.vkpartner.ru/artifactory/maven")
            url = uri("https://nexus-external.rustore.ru/repository/maven-rustore-exposed/")
        }
    }
}

rootProject.name = "Cinema Opinion"
include(":app")
include(":intro")
include(":auth")
include(":core")
include(":ui")
include(":backend")
