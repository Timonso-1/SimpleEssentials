buildscript {
    repositories {
        gradlePluginPortal()
        maven("https://reposilite.slne.dev/releases")
    }
    dependencies {
        classpath("dev.slne.surf.api:surf-api-gradle-plugin:+")
    }
}

plugins {
    id("dev.slne.surf.api.gradle.paper-plugin")
}

group = "dev.timonso"
version = findProperty("version") as String

surfPaperPluginApi {
    mainClass("de.timonso.simpleEssentials.PaperMain")
    generateLibraryLoader(false)

    authors.addAll("Timonso")
    description = "SimpleEssentials adds many useful features."
}