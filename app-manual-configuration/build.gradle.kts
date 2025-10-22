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

    implementation("io.opentelemetry:opentelemetry-sdk:1.55.0")
    implementation("io.opentelemetry:opentelemetry-sdk-extension-incubator:1.55.0-alpha")
    implementation("io.opentelemetry:opentelemetry-exporter-otlp:1.55.0")
    implementation("io.opentelemetry.contrib:opentelemetry-samplers:1.51.0-alpha")
    implementation("io.opentelemetry.instrumentation:opentelemetry-okhttp-3.0:2.21.0-alpha")
}

application {
    mainClass = "org.example.app.App"
}
