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
    id("maven-publish")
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

publishing {
    publications {
        create<MavenPublication>("maven") {
            artifactId = project.name.lowercase()
            from(components["java"])
        }
    }
    repositories {
        maven {
            name = "timonso"
            url = uri(
                if (version.toString().endsWith("SNAPSHOT")) "https://repo.timonso.de/snapshots"
                else "https://repo.timonso.de/releases"
            )
            credentials {
                username = providers.gradleProperty("swell.repo.user").orNull ?: System.getenv("SWELL_REPO_USER")
                password = providers.gradleProperty("swell.repo.token").orNull ?: System.getenv("SWELL_REPO_TOKEN")
            }
        }
    }
}
