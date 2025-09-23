package com.vvauban;

import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.junit.TestProfile;
import io.quarkus.test.junit.QuarkusTestProfile;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
@TestProfile(EnvResourceTest.EnvTestProfile.class)
class EnvResourceTest {

    // Override config just for this test run
    public static class EnvTestProfile implements QuarkusTestProfile {
        @Override
        public Map<String, String> getConfigOverrides() {
            return Map.of("env.type", "prod");
        }
    }

    @Test
    void getEnv_returnsConfiguredEnvironment() {
        given()
            .when().get("/env")
            .then()
            .statusCode(200)
            .body(is("Environment: prod"));
    }
}
