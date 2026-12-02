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
    versionCatalogs {
        create("latexlibs") {
            from(files("gradle/libs.versions.toml"))
        }
    }
}

rootProject.name = "latex-handwriter"

include(":app")
include(":core:domain")
include(":core:data")
