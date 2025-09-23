package com.vvauban;

import org.eclipse.microprofile.config.inject.ConfigProperty;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
 public class FeatureService {
      @Inject
      @ConfigProperty(name = "feature.enabled")
      boolean enabled;
      public String execute() {
        return enabled ? "Feature is ON" : "Feature is OFF";
      }
 }