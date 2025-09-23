package com.vvauban;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
class GreetingResourceTest {

    @InjectMock
    AppNameService appNameService;

    @Test
    void hello_returnsAppName_fromService() {
        Mockito.when(appNameService.getAppName()).thenReturn("my-app");

        given()
            .when().get("/hello")
            .then()
            .statusCode(200)
            .body(is("my-app"));
    }
}
