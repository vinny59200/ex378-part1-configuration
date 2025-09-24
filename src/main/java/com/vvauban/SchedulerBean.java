package com.vvauban;

import org.eclipse.microprofile.config.inject.ConfigProperty;

import io.quarkus.scheduler.Scheduled;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
 public class SchedulerBean {
      @Inject
      @ConfigProperty(name = "job.message")
      String message;
      @Scheduled(every = "10s")
      void run() {
        System.out.println("Job says: " + message);
      }
 }
