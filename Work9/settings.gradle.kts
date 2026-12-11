pluginManagement { repositories { google(); mavenCentral(); gradlePluginPortal() } }
dependencyResolutionManagement { repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS); repositories { google(); mavenCentral() } }
rootProject.name = "Work9"
include(":app")
include(":busschedule")
include(":dessertrelease")
include(":sqlbasics")
include(":flightsearch")
