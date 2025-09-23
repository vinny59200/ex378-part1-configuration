package com.vvauban;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/hello")
public class GreetingResource {

    @Inject
    LoggerService loggerService;

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {
        loggerService.log("yahoo!");
        return "Hello from Quarkus REST";
    }
}
