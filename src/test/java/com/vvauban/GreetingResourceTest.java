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
    DatabaseService databaseService;

    @Test
    void hello_returnsJdbcUrl() {
        Mockito.when(databaseService.getJdbcUrl())
               .thenReturn("jdbc:postgresql://localhost:5432/mydb");

        given()
            .when().get("/hello")
            .then()
            .statusCode(200)
            .body(is("jdbc:postgresql://localhost:5432/mydb"));

        Mockito.verify(databaseService).getJdbcUrl();
        Mockito.verifyNoMoreInteractions(databaseService);
    }
}
