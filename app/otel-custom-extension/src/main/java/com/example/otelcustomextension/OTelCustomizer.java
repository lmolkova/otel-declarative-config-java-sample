package com.example.otelcustomextension;

import com.google.auto.service.AutoService;
import io.opentelemetry.api.common.AttributeKey;
import io.opentelemetry.api.trace.SpanKind;
import io.opentelemetry.sdk.autoconfigure.spi.AutoConfigurationCustomizer;
import io.opentelemetry.sdk.autoconfigure.spi.AutoConfigurationCustomizerProvider;
import io.opentelemetry.contrib.sampler.RuleBasedRoutingSampler;
import io.opentelemetry.sdk.trace.samplers.Sampler;

@AutoService(AutoConfigurationCustomizerProvider.class)
public class OTelCustomizer implements AutoConfigurationCustomizerProvider {

    @Override
    public void customize(AutoConfigurationCustomizer autoConfiguration) {
        Sampler ruleBasedSampler = RuleBasedRoutingSampler.builder(SpanKind.CLIENT, Sampler.alwaysOn())
                .drop(AttributeKey.stringKey("http.request.method"), "OPTIONS")
                .build();

        autoConfiguration.addTracerProviderCustomizer(
                (tracerProvider, props) -> tracerProvider.setSampler(ruleBasedSampler));
    }
}