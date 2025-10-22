plugins {
    id("java-library")
    id("com.gradleup.shadow") version "9.0.1"
}

dependencies {
    implementation("io.opentelemetry.contrib:opentelemetry-samplers:1.51.0-alpha")
    implementation("io.opentelemetry:opentelemetry-sdk-extension-autoconfigure-spi:1.55.0")
    implementation("com.google.auto.service:auto-service:1.1.1")
    annotationProcessor("com.google.auto.service:auto-service:1.1.1")
}

group = "com.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

tasks.shadowJar {
    archiveClassifier.set("all")
    mergeServiceFiles()
}

tasks.assemble {
    dependsOn(tasks.shadowJar)
}
