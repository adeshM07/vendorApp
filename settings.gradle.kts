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
        mavenCentral()
    }
}
rootProject.name = "L2BVendorApp"
include(":app")
include(":core:core-common")
include(":core:core-designsystem")
include(":core:core-ui")
include(":core:core-navigation")
include(":core:core-network")
include(":core:core-storage")
include(":core:core-auth")
include(":core:core-testing")
include(":feature:onboarding")
include(":feature:materials")
include(":feature:rental")
include(":feature:operator")
include(":feature:help-legal")
