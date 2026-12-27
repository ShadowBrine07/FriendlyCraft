plugins {
    id("dev.kikugie.stonecutter")
    id("fabric-loom") version "1.9-SNAPSHOT" apply false
}

val rootMcVersion: String =
    (findProperty("mcVersion") as? String)
        ?: stonecutter.current?.version
        ?: "1.21.1"

allprojects {
    group = providers.gradleProperty("maven_group").getOrElse("com.shadowbrine.friendlycraft")
    version = providers.gradleProperty("mod_version").getOrElse("0.1.0")

    repositories {
        mavenCentral()
        maven("https://maven.fabricmc.net/")
    }
}

subprojects {
    apply(plugin = "fabric-loom")

    val versionName = project.name
    val mcVersion: String =
        (findProperty("mcVersion") as? String)
            ?: versionName.takeIf { it.startsWith("1.") }
            ?: rootMcVersion

    extra.set("mcVersion", mcVersion)

    base {
        archivesName.set("friendlycraft-$mcVersion")
    }

    dependencies {
        "minecraft"("com.mojang:minecraft:$mcVersion")
        "mappings"("net.fabricmc:yarn:$mcVersion+build.1:v2")
        "modImplementation"("net.fabricmc:fabric-loader:0.16.9")
    }

    tasks.withType<JavaCompile>().configureEach {
        options.release.set(21)
    }
}
