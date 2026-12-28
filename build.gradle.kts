plugins {
	alias(libs.plugins.loom)
    `maven-publish`
}

group = "io.github.tropheusj"

val buildNum = providers.environmentVariable("GITHUB_RUN_NUMBER")
    .filter(String::isNotEmpty)
	.map { "build.$it" }
    .orElse("local")
    .get()

version = "0.1.0+$buildNum-mc${libs.versions.minecraft.get()}"

repositories {
    exclusiveContent {
        forRepositories(maven("https://api.modrinth.com/maven")).filter {
            includeGroup("maven.modrinth")
        }
    }
}

dependencies {
	minecraft(libs.minecraft)
    implementation(libs.bundles.fabric)
    localRuntime(libs.bundles.dev)
}

tasks.processResources {
	val properties: Map<String, Any> = mapOf(
		"version" to version,
        "minecraft_version" to libs.versions.minecraft.get(),
		"loader_version" to libs.versions.fabric.loader.get(),
		"fapi_version" to libs.versions.fabric.api.get()
	)

	filesMatching("fabric.mod.json") {
		expand(properties)
	}
}

tasks.test {
    // we don't have unit tests, we have a test mod
    failOnNoDiscoveredTests = false
}

loom {
    splitEnvironmentSourceSets()

	runs {
		register("testmodClient") {
			client()
			displayName = "Testmod Client"
            sourceSet = sourceSets.test.name
		}
		register("testmodServer") {
			server()
			displayName = "Testmod Server"
            sourceSet = sourceSets.test.name
		}
		register("gametest") {
			server()
            sourceSet = sourceSets.test.name
            generateRunConfig = false // this is meant for CI
            systemProperties.put("fabric-api.gametest", "true")
            systemProperties.put("fabric-api.gametest.report-file", "${layout.buildDirectory}/junit.xml")
            runDirectory = file("run/gametest_server")
		}

        configureEach {
            systemProperties.put("mixin.debug.export", "true")
        }
	}
}

java {
	withSourcesJar()
    toolchain.languageVersion = JavaLanguageVersion.of(25)
}

publishing {
	publications {
		register<MavenPublication>("mavenJava") {
			from(components["java"])
		}
	}

	repositories {
        listOf("Releases", "Snapshots").forEach {
            maven("https://mvn.devos.one/${it.lowercase()}") {
                name = "devOs$it"
                credentials(PasswordCredentials::class)
            }
        }
	}
}
