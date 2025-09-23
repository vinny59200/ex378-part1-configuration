package com.vvauban;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
class GreetingResourceTest {

    @Test
    void hello_returnsSettingsMapToString() {
        given()
            .when().get("/hello")
            .then()
            .statusCode(200)
            // Matches LinkedHashMap insertion order from producer above
            .body(is("{color=blue, size=42}"));
    }
}
