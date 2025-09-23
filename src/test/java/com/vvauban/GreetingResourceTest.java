package com.vvauban;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;

@QuarkusTest
class GreetingResourceTest {

    @InjectMock
    FeatureService featureService;

    @Test
    void hello_returnsResultFromFeatureService() {
        Mockito.when(featureService.execute()).thenReturn("feature-ok");

        given()
            .when().get("/hello")
            .then()
            .statusCode(200)
            .body(is("feature-ok"));

        Mockito.verify(featureService).execute();
        Mockito.verifyNoMoreInteractions(featureService);
    }
}
