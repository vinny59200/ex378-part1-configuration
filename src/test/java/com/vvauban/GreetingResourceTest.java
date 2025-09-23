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
    TimeoutService timeoutService;

    @Test
    void hello_returnsTimeoutAsString() {
        Mockito.when(timeoutService.getTimeout()).thenReturn(30); // or long value if your method returns long

        given()
            .when().get("/hello")
            .then()
            .statusCode(200)
            .body(is("30"));

        Mockito.verify(timeoutService).getTimeout();
        Mockito.verifyNoMoreInteractions(timeoutService);
    }
}
