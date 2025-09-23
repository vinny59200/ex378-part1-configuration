package com.vvauban;

import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.InjectMock;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
class GreetingResourceTest {

    @InjectMock
    LoggerService loggerService;

    @Test
    void hello_logsAndReturnsMessage() {
        given()
            .when().get("/hello")
            .then()
            .statusCode(200)
            .body(is("Hello from Quarkus REST"));

        Mockito.verify(loggerService).log("yahoo!");
        Mockito.verifyNoMoreInteractions(loggerService);
    }
}
