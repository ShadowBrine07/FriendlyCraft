plugins {
    id("fabric-loom") version "1.9.2"
    id("maven-publish")
}

val mcVersion: String =
    (findProperty("minecraft_version") as? String)?.takeIf { it.isNotBlank() }
        ?: project.name

fun prop(vararg keys: String): String? =
    keys.firstNotNullOfOrNull { key ->
        (findProperty(key) as? String)?.takeIf { it.isNotBlank() }
    }

val minecraftVersion: String = mcVersion

val loaderVersion: String =
    prop("loader_version", "fabric_loader_version")
        ?: error("Missing loader_version for :$mcVersion")

val fabricApiVersion: String =
    prop("fabric_api_version", "fabric_version", "fapi_version")
        ?: error("Missing fabric_api_version for :$mcVersion")

val yarnMappings: String? =
    prop("yarn_mappings", "yarn_version")

base {
    archivesName.set("${prop("archives_base_name") ?: "friendlycraft"}-$mcVersion")
}

version = "${prop("mod_version") ?: "0.1.0"}+$mcVersion"
group = prop("maven_group") ?: "com.example.friendlycraft"

repositories {
    mavenCentral()
    maven("https://maven.fabricmc.net/")
    maven("https://maven.kikugie.dev/releases")
    maven("https://maven.kikugie.dev/snapshots")
}

dependencies {
    minecraft("com.mojang:minecraft:$minecraftVersion")

    if (yarnMappings != null) {
        mappings("net.fabricmc:yarn:$yarnMappings:v2")
    } else {
        mappings(loom.officialMojangMappings())
    }

    modImplementation("net.fabricmc:fabric-loader:$loaderVersion")
    modImplementation("net.fabricmc.fabric-api:fabric-api:$fabricApiVersion")
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
    withSourcesJar()
}

tasks.processResources {
    inputs.property("version", project.version)
    inputs.property("minecraft_version", minecraftVersion)
    inputs.property("loader_version", loaderVersion)

    filesMatching("fabric.mod.json") {
        expand(
            "version" to project.version,
            "minecraft_version" to minecraftVersion,
            "loader_version" to loaderVersion
        )
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.release.set(21)
    options.encoding = "UTF-8"
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            from(components["java"])
        }
    }
}

fun prop(vararg keys: String): String? =
    keys.firstNotNullOfOrNull { key ->
        (findProperty(key) as? String)?.takeIf { it.isNotBlank() }
    }

val minecraftVersion: String =
    prop("minecraft_version", "mc_version") ?: mcVersion

val loaderVersion: String =
    prop("loader_version", "fabric_loader_version")
        ?: error("Missing loader_version for :$mcVersion")

val fabricApiVersion: String =
    prop("fabric_api_version", "fabric_version", "fapi_version")
        ?: error("Missing fabric_api_version for :$mcVersion")

val yarnMappings: String? =
    prop("yarn_mappings", "yarn_version")

base {
    archivesName.set("${prop("archives_base_name") ?: "friendlycraft"}-$mcVersion")
}

version = "${prop("mod_version") ?: "0.1.0"}+$mcVersion"
group = prop("maven_group") ?: "com.example.friendlycraft"

repositories {
    mavenCentral()
    maven("https://maven.fabricmc.net/")
    maven("https://maven.kikugie.dev/releases")
    maven("https://maven.kikugie.dev/snapshots")
}

dependencies {
    minecraft("com.mojang:minecraft:$minecraftVersion")

    if (yarnMappings != null) {
        mappings("net.fabricmc:yarn:$yarnMappings:v2")
    } else {
        mappings(loom.officialMojangMappings())
    }

    modImplementation("net.fabricmc:fabric-loader:$loaderVersion")
    modImplementation("net.fabricmc.fabric-api:fabric-api:$fabricApiVersion")
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
    withSourcesJar()
}

tasks.processResources {
    inputs.property("version", project.version)
    inputs.property("minecraft_version", minecraftVersion)
    inputs.property("loader_version", loaderVersion)

    filesMatching("fabric.mod.json") {
        expand(
            "version" to project.version,
            "minecraft_version" to minecraftVersion,
            "loader_version" to loaderVersion
        )
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.release.set(21)
    options.encoding = "UTF-8"
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            from(components["java"])
        }
    }
}
