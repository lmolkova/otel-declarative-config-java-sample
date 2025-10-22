# Declarative configuration in OTel: demo

This repo contains two simple Java applications: [`app`](./app/) and [`app-declarative-config`](./app-declarative-config/).
The application code is identical, and both use [OTel Java agent](https://github.com/open-telemetry/opentelemetry-java-instrumentation).

They are different in a way OTel is configured:

- `app-declarative-config` uses [config](./app-declarative-config/otel-config.yaml) to configure custom sampler.
- `app` uses the same sampler, but configures it using [Java agent extensions](https://github.com/open-telemetry/opentelemetry-java-instrumentation/blob/main/examples/extension/README.md) - the easiest approach prior to declarative config
  to customize OTel behavior.

## How to run

1. Run local Grafana LGTM stack:

    ```bash
    docker run -p 3000:3000 -p 4317:4317 -p 4318:4318 --rm -ti grafana/otel-lgtm
    ```

2. Run `app-declarative-config` with

    ```bash
    ./gradlew app-declarative-config:run
    ```

3. Run `app` (without declarative config) with

   ```bash
   ./gradlew app:otel-custom-extension:build && ./gradlew app:app:run
   ```

Applications produce identical traces (except for the `service.name`).

The key point is that setup without declarative config is more complicated:
[`otel-custom-extension`](./app/otel-custom-extension/) is needed to supply custom sampler implementation.

[Manual configuration](./app-manual-configuration/src/main/java/org/example/app/App.java) shows
a small part of how purely programmatic OTel onboarding looks like.
