// Ce que tous les dépôts CubixMC ont en commun : le JDK, où trouver les bibliothèques, leurs
// versions, et les dépôts voisins dont on compile les sources (clonés à côté).
//
//     pluginManagement { includeBuild("../cubix-api/build-logic") }
//     plugins { id("cubix.settings") }

import org.gradle.api.initialization.resolve.RepositoriesMode

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention")
}

val api = settingsDir.resolve("../cubix-api").canonicalFile

dependencyResolutionManagement {
    repositoriesMode = RepositoriesMode.FAIL_ON_PROJECT_REPOS
    repositories {
        mavenCentral()
    }
}

// Dans cubix-api lui-même, Gradle lit déjà son gradle/libs.versions.toml.
if (settingsDir.canonicalFile != api) {
    dependencyResolutionManagement {
        versionCatalogs {
            create("libs") { from(files(api.resolve("gradle/libs.versions.toml"))) }
        }
    }
    includeBuild(api) {
        dependencySubstitution {
            substitute(module("fr.cubixmc:cubix-api")).using(project(":api"))
        }
    }
}
