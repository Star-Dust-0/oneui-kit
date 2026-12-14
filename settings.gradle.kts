pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

// GitHub Packages needs a token even for public packages. The values come from the
// GH_USERNAME / GH_ACCESS_TOKEN environment (CI secrets) or from ~/.gradle/gradle.properties
// as ghUsername / ghToken locally. Nothing secret is ever committed.
val ghUsername: String = providers.gradleProperty("ghUsername").orNull
    ?: System.getenv("GH_USERNAME").orNull
    ?: ""
val ghToken: String = providers.gradleProperty("ghToken").orNull
    ?: System.getenv("GH_ACCESS_TOKEN").orNull
    ?: ""
val hasPackagesCredentials = ghUsername.isNotEmpty() && ghToken.isNotEmpty()

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven {
            name = "OneUiDesignPackages"
            url = uri("https://maven.pkg.github.com/tribalfs/oneui-design")
            if (hasPackagesCredentials) {
                credentials {
                    username = ghUsername
                    password = ghToken
                }
            }
        }
        maven {
            name = "SeslAndroidxPackages"
            url = uri("https://maven.pkg.github.com/tribalfs/sesl-androidx")
            if (hasPackagesCredentials) {
                credentials {
                    username = ghUsername
                    password = ghToken
                }
            }
        }
        maven {
            name = "SeslMaterialPackages"
            url = uri("https://maven.pkg.github.com/tribalfs/sesl-material-components-android")
            if (hasPackagesCredentials) {
                credentials {
                    username = ghUsername
                    password = ghToken
                }
            }
        }
    }
}

rootProject.name = "oneui-kit"
include(":oneui")
include(":demo")
