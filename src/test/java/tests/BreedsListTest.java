package tests;

import io.qameta.allure.Description;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class BreedsListTest extends BaseTest {

    @Test
    @Description("Valida que o endpoint /breeds/list/all retorna todas as raças com status 200 e formato válido")
    void testListAllBreeds() {
        Response response =
                given()
                .when()
                    .get("/breeds/list/all")
                .then()
                    .statusCode(200)
                    .body("status", equalTo("success"))
                    .body("message", notNullValue())
                    .extract().response();

        System.out.println(response.prettyPrint());
    }
}
