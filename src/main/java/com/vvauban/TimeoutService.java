package com.vvauban;

import org.eclipse.microprofile.config.inject.ConfigProperty;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
 public class TimeoutService {
      @Inject
      @ConfigProperty(name = "request.timeout", defaultValue = "5000")
      int timeout;
      public int getTimeout() {
        return timeout;
      }
 }
