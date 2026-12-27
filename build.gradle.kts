import net.fabricmc.loom.task.RemapJarTask

plugins {
    id("fabric-loom") version "1.9-SNAPSHOT"
    kotlin("jvm") version "2.0.21"
}

val mcVersion: String =
    (findProperty("mcVersion") as String?)
        ?: (findProperty("minecraft_version") as String?)
        ?: "1.21.1"

val minecraftVersion: String =
    (findProperty("minecraftVersion") as String?)
        ?: (findProperty("minecraft_version") as String?)
        ?: mcVersion

val yarnMappings: String? = findProperty("yarn_mappings") as String?
val fabricApiVersion: String? = findProperty("fabric_api") as String?

version = minecraftVersion
group = "com.shadowbrine.friendlycraft"

configure<org.gradle.api.plugins.BasePluginExtension> {
    archivesName.set("friendlycraft-$mcVersion")
}

repositories {
    mavenCentral()
    maven("https://maven.fabricmc.net/")
}

dependencies {
    minecraft("com.mojang:minecraft:$minecraftVersion")
    if (!yarnMappings.isNullOrBlank()) {
        mappings("net.fabricmc.yarn:$yarnMappings")
    } else {
        mappings(loom.officialMojangMappings())
    }

    modImplementation("net.fabricmc.fabric-api:fabric-api:$fabricApiVersion")
}

tasks.processResources {
    inputs.property("version", project.version)
    filesMatching("fabric.mod.json") {
        expand("version" to project.version)
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.release.set(21)
}

java {
    withSourcesJar()
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

tasks.jar {
    archiveClassifier.set("dev")
}

tasks.named<RemapJarTask>("remapJar") {
    archiveClassifier.set("")
}
