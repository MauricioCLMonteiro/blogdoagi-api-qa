package tests;

import io.qameta.allure.Description;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class RandomImageTest extends BaseTest {

    @Test
    @Description("Valida que o endpoint /breeds/image/random retorna uma imagem aleatória válida")
    void testRandomImage() {
        Response response =
                given()
                .when()
                    .get("/breeds/image/random")
                .then()
                    .statusCode(200)
                    .body("status", equalTo("success"))
                    .body("message", containsString("https://images.dog.ceo/breeds/"))
                    .extract().response();

        System.out.println(response.prettyPrint());
    }
}
