package com.vvauban;

import org.eclipse.microprofile.config.inject.ConfigProperty;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
 public class DatabaseService {
      private final String jdbcUrl;
      @Inject
      public DatabaseService(@ConfigProperty(name = "db.url") String jdbcUrl) {
        this.jdbcUrl = jdbcUrl;
      }
      public String getJdbcUrl() {
        return jdbcUrl;
      }
 }