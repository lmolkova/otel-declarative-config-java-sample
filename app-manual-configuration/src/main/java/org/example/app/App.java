package org.example.app;
import io.opentelemetry.api.common.Attributes;
import io.opentelemetry.api.trace.Span;
import io.opentelemetry.api.trace.StatusCode;
import io.opentelemetry.api.trace.Tracer;
import io.opentelemetry.context.Scope;
import io.opentelemetry.instrumentation.okhttp.v3_0.OkHttpTelemetry;
import io.opentelemetry.api.OpenTelemetry;
import io.opentelemetry.api.common.AttributeKey;
import io.opentelemetry.api.trace.SpanKind;
import io.opentelemetry.contrib.sampler.RuleBasedRoutingSampler;
import io.opentelemetry.exporter.otlp.trace.OtlpGrpcSpanExporter;
import io.opentelemetry.sdk.OpenTelemetrySdk;
import io.opentelemetry.sdk.resources.Resource;
import io.opentelemetry.sdk.trace.SdkTracerProvider;
import io.opentelemetry.sdk.trace.export.BatchSpanProcessor;
import io.opentelemetry.sdk.trace.samplers.Sampler;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import java.io.IOException;
import java.util.UUID;

public class App {
    private static final OpenTelemetry otel = setupOpenTelemetry();
    private static final Call.Factory client = createTracedClient(otel);

    public static Call.Factory createTracedClient(OpenTelemetry openTelemetry) {
        return OkHttpTelemetry.builder(openTelemetry).build().newCallFactory(new OkHttpClient());
    }

    public static void main(String[] args) throws IOException {
        Tracer tracer = otel.getTracer("app");
        Span span = tracer.spanBuilder("main").startSpan();
        try (Scope scope = span.makeCurrent()) {
            makeHttpCall("https://example.com", "GET");

            makeHttpCall("https://example.com", "OPTIONS");
        } catch (Throwable t) {
            span.setStatus(StatusCode.ERROR, t.getMessage());
        } finally {
            span.end();
        }
    }

    private static OpenTelemetrySdk setupOpenTelemetry() {
        Sampler ruleBasedSampler = RuleBasedRoutingSampler.builder(SpanKind.CLIENT, Sampler.alwaysOn())
                .drop(AttributeKey.stringKey("http.request.method"), "OPTIONS")
                .build();

        Resource resource = Resource.create(Attributes.builder()
                .put(AttributeKey.stringKey("service.name"), "app-manual-configuration")
                .put(AttributeKey.stringKey("service.instance.id"), UUID.randomUUID().toString())
                .build());

        OpenTelemetrySdk otel = OpenTelemetrySdk.builder()
                .setTracerProvider(
                        SdkTracerProvider.builder()
                                .setResource(resource)
                                .setSampler(ruleBasedSampler)
                                .addSpanProcessor(BatchSpanProcessor.builder(OtlpGrpcSpanExporter.builder().build()).build())
                                .build())
                .buildAndRegisterGlobal();

        Runtime.getRuntime().addShutdownHook(new Thread(otel::close));

        return otel;
    }

    private static Response makeHttpCall(String url, String method) throws IOException {
        Request request = new Request.Builder()
                .url(url)
                .method(method, null)
                .build();
        Response response = client.newCall(request).execute();
        System.out.println(method + " " + url + ", response code: " + response.code());
        return response;
    }
}
