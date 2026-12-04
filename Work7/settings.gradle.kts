pluginManagement {
    repositories { google(); mavenCentral(); gradlePluginPortal() }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories { google(); mavenCentral() }
}
rootProject.name = "Work7"
// Модули приложений этой работы.
include(":app")
include(":lunchtray")
include(":reply")
include(":sports")
include(":mycity")
