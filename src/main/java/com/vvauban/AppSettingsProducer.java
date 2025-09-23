package com.vvauban;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.Config;
import io.quarkus.arc.DefaultBean;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@ApplicationScoped
public class AppSettingsProducer {

    private static final String PREFIX = "app.settings.";

    @Inject
    Config config;

    @Produces
    @ApplicationScoped
    @DefaultBean
    public Map<String, String> appSettings() {
        Map<String, String> out = new HashMap<>();
        for (String name : config.getPropertyNames()) {
            if (name.startsWith(PREFIX)) {
                String key = name.substring(PREFIX.length());
                config.getOptionalValue(name, String.class).ifPresent(v -> out.put(key, v));
            }
        }
        return Collections.unmodifiableMap(out);
    }
}
