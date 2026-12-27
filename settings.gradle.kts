pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()
        maven("https://maven.fabricmc.net/")
        maven("https://maven.kikugie.dev/releases")
        maven("https://maven.kikugie.dev/snapshots")
    }
}

plugins {
    id("dev.kikugie.stonecutter") version "0.5.1"
}

stonecutter {
    kotlinController = true
    centralScript = "build.gradle.kts"

    shared {
        vers("1.21", "1.21")
        vers("1.21.1", "1.21.1")
        vers("1.21.2", "1.21.2")
        vers("1.21.3", "1.21.3")
        vers("1.21.4", "1.21.4")
        vers("1.21.5", "1.21.5")
        vers("1.21.6", "1.21.6")
        vers("1.21.7", "1.21.7")
        vers("1.21.8", "1.21.8")
        vers("1.21.9", "1.21.9")
        vers("1.21.10", "1.21.10")
        vers("1.21.11", "1.21.11")
    }

    create(rootProject)
}
