pluginManagement {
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
        mavenCentral { url = uri("https://repo.maven.apache.org/maven2/") } // Force URL
        maven { url = uri("https://jitpack.io") }
    }
}

rootProject.name = "Java application"
include(":app")
