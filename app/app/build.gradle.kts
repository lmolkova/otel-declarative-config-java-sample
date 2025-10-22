plugins {
    java
    application
}

repositories {
    // Use Maven Central for resolving dependencies.
    mavenCentral()
}


dependencies {
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("io.opentelemetry.instrumentation:opentelemetry-instrumentation-annotations:2.20.1")
}

application {
    mainClass = "org.example.app.App"
    applicationDefaultJvmArgs = listOf(
        "-javaagent:../../opentelemetry-javaagent.jar",
        "-Dotel.javaagent.extensions=../otel-custom-extension/build/libs/otel-custom-extension-1.0-SNAPSHOT.jar",
        "-Dotel.service.name=app")
}
