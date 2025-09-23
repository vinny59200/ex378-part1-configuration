package com.vvauban;

import java.util.List;

import org.eclipse.microprofile.config.inject.ConfigProperty;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class LocaleService {
    @Inject
    @ConfigProperty(name = "supported.locales")
    List<String> locales;

    public List<String> getLocales() {
        return locales;
    }
}