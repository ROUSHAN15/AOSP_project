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
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "ActivityTraceApp"
include(":app")
include(":app:servicecontrollerapp")
include(":servicecontrollerapp")
include(":systemeventlistenerapp")
include(":notescontentproviderapp")
include(":intentfilterexplorerapp")
