package com.vvauban;

import org.eclipse.microprofile.config.inject.ConfigProperty;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
 public class AppNameService {
      @Inject
      @ConfigProperty(name = "app.name")
      String appName;
      public String getAppName() {
        return appName;
      }
 }
