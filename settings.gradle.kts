pluginManagement {
    includeBuild("build-logic")
}

plugins {
    id("cubix.settings")
}

rootProject.name = "cubix-api"

include("api")
