package com.vvauban;

import org.eclipse.microprofile.config.inject.ConfigProperty;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class LoggerService {
    @Inject
    @ConfigProperty( name = "logging.verbose" )
    boolean verbose;

    public void log( String message ) {
        if ( verbose ) {
            System.out.println( "[VERBOSE] " + message );
        }
    }
}