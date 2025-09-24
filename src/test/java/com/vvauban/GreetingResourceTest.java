package com.vvauban;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;

@QuarkusTest
class GreetingResourceTest {

    @InjectMock
    AppConfig appConfig; // CDI mock of the bean injected in the resource

    @Test
    void hello_returnsThemeFromAppConfig() {
        when(appConfig.getTheme()).thenReturn("dark");

        given()
          .when().get("/hello")
          .then()
            .statusCode(200)
            .contentType("text/plain")
            .body(is("dark"));
    }
}
