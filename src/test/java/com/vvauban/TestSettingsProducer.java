package com.vvauban;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;

import java.util.LinkedHashMap;
import java.util.Map;

@ApplicationScoped
public class TestSettingsProducer {

    @Produces
    @ApplicationScoped
    public Map<String, String> settings() {
        // LinkedHashMap => stable iteration order for toString()
        Map<String, String> m = new LinkedHashMap<>();
        m.put("color", "blue");
        m.put("size", "42");
        return m;
    }
}
