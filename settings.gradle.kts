plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

rootProject.name = "declarative-config-demo"
include("app-declarative-config", "app:otel-custom-extension", "app:app", "app-manual-configuration")
