plugins {
    alias(libs.plugins.kotlin.multiplatform)
    `maven-publish`
}

kotlin {
    jvmToolchain(17)

    jvm()
    iosArm64()
    iosSimulatorArm64()

    // Deliberately has no dependencies at all. These are plain data shapes.
}

tasks.register("test") {
    group = "verification"
    description = "Runs JVM unit tests."
    dependsOn("jvmTest")
}

publishing {
    publications.withType<MavenPublication> {
        pom {
            name.set("Media Literacy Model")
            description.set("Core domain models and categories for media literacy headline analysis.")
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
