plugins {
    id("net.fabricmc.fabric-loom") version "1.15.4"
    id("io.freefair.lombok") version "8.14"
}

group = "com.redsmods.sound_physics_perfected"
version = "1.17.0-alpha+26.1.2-fabric"
base { archivesName.set("sound_physics_perfected") }

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
    withSourcesJar()
}

repositories {
    mavenCentral()
    maven("https://maven.fabricmc.net")
    maven("https://maven.isxander.dev/releases")
    maven("https://maven.terraformersmc.com")
    maven("https://maven.maxhenkel.de/repository/public")
}

dependencies {
    minecraft("com.mojang:minecraft:26.1.2")

    implementation("net.fabricmc:fabric-loader:0.18.4")
    implementation("net.fabricmc.fabric-api:fabric-api:0.146.1+26.1.2")
    implementation("dev.isxander:yet-another-config-lib:3.9.3+26.1-fabric")

    compileOnly("com.terraformersmc:modmenu:18.0.0-alpha.8")
    compileOnly("de.maxhenkel.voicechat:voicechat-api:2.6.0")
}

loom {
    mixin {
        defaultRefmapName.set("sound_physics_perfected.refmap.json")
    }
    runs {
        named("client") {
            client()
            configName = "Fabric Client"
            ideConfigGenerated(true)
            runDir("run")
        }
        remove(getByName("server"))
    }
}

sourceSets {
    main {
        resources {
            exclude("META-INF/mods.toml")
            exclude("META-INF/neoforge.mods.toml")
        }
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.release.set(25)
}

tasks.processResources {
    val props = mapOf(
        "id" to "sound_physics_perfected",
        "version" to project.version.toString(),
        "name" to "Sound Physics Perfected",
        "description" to "Ray Traced Audio Implementation!!",
        "modrinth" to "https://modrinth.com/mod/sound-physics-perfected",
        "source" to "https://github.com/FalseMSP/SoundPhysicsPerfected",
        "issues" to "https://github.com/FalseMSP/SoundPhysicsPerfected/issues",
        "license" to "MIT",
        "mcdep" to ">=26.1 <=26.1.2",
        "yacl_version" to "3.9.3",
        "voicechat_api_version" to "2.6.0",
        "discord" to "https://discord.gg/dMAsTxbVar"
    )
    inputs.properties(props)
    filesMatching("fabric.mod.json") {
        expand(props)
    }
}
