package com.vvauban;

import org.eclipse.microprofile.config.inject.ConfigProperty;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
 public class AppConfig {
      @Inject
      @ConfigProperty(name = "app.theme")
      String theme;
      public String getTheme() {
        return theme;
      }
 }
