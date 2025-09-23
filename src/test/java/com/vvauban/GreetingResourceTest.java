package com.vvauban;

import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.InjectMock;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
class GreetingResourceTest {

    @InjectMock
    LocaleService localeService;

    @Test
    void hello_returnsLocalesToString() {
        Mockito.when(localeService.getLocales())
               .thenReturn(List.of("fr_FR", "en_US"));

        given()
            .when().get("/hello")
            .then()
            .statusCode(200)
            .body(is("[fr_FR, en_US]"));

        Mockito.verify(localeService).getLocales();
        Mockito.verifyNoMoreInteractions(localeService);
    }
}
