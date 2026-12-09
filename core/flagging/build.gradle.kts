plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.kotlin.serialization)
    `maven-publish`
}

val generatedRulePackDir = layout.buildDirectory.dir("generated/rulepack")
val rulePackJsonFile = layout.projectDirectory.file("src/jvmMain/resources/rulepack-v1.json")

val generateBundledRulePack by tasks.registering {
    inputs.file(rulePackJsonFile)
    outputs.dir(generatedRulePackDir)
    doLast {
        val text = rulePackJsonFile.asFile.readText(Charsets.UTF_8)
        val outFile = generatedRulePackDir.get().file("com/medialiteracy/flagging/BundledRulePack.kt").asFile
        outFile.parentFile.mkdirs()
        val chunks = text.chunked(8000).joinToString(",\n") { chunk ->
            val escaped = chunk
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("$", "\\$")
                .replace("\r", "\\r")
                .replace("\n", "\\n")
                .replace("\t", "\\t")
            "    \"$escaped\""
        }
        outFile.writeText(
            "package com.medialiteracy.flagging\n\n" +
                "internal val BUNDLED_RULEPACK_JSON: String = listOf(\n" +
                chunks +
                "\n).joinToString(\"\")\n",
            Charsets.UTF_8,
        )
    }
}

kotlin {
    jvmToolchain(17)

    jvm()
    iosArm64()
    iosSimulatorArm64()

    sourceSets {
        commonMain {
            kotlin.srcDir(generateBundledRulePack)
            dependencies {
                api(project(":core:model"))
                implementation(libs.kotlinx.serialization.json)
            }
        }
        commonTest.dependencies {
            implementation(kotlin("test"))
        }
    }
}

tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompilationTask<*>>().configureEach {
    dependsOn(generateBundledRulePack)
}

tasks.named<Test>("jvmTest") { useJUnitPlatform() }

val jvmTestTask = tasks.named<Test>("jvmTest")
tasks.register<Test>("checkRulePack") {
    description = "Runs static lint analysis on rulepack-v1.json to ensure pattern validity and zero dead rules."
    group = "verification"
    testClassesDirs = jvmTestTask.get().testClassesDirs
    classpath = jvmTestTask.get().classpath
    useJUnitPlatform()
    filter {
        includeTestsMatching("com.medialiteracy.flagging.RulePackLintTest")
    }
}

tasks.named("check") {
    dependsOn("checkRulePack")
}

tasks.register("test") {
    group = "verification"
    description = "Runs JVM unit tests."
    dependsOn("jvmTest")
}

publishing {
    publications.withType<MavenPublication> {
        pom {
            name.set("Media Literacy Flagging")
            description.set("Deterministic rule pack and pattern detection for media literacy.")
            url.set("https://github.com/textbooknarcissism/media-literacy-engine")
            licenses {
                license {
                    name.set("Apache License, Version 2.0")
                    url.set("https://www.apache.org/licenses/LICENSE-2.0")
                }
            }
        }
    }
}
