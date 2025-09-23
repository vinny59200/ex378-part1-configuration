package com.vvauban;

import org.eclipse.microprofile.config.inject.ConfigProperty;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/env")
 public class EnvResource {
      @Inject
      @ConfigProperty(name = "env.type")
      String envType;
      @GET
      public String getEnv() {
        return "Environment: " + envType;
      }
 }
