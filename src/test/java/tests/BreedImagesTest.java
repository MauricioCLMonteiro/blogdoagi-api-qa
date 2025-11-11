package tests;

import io.qameta.allure.Description;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class BreedImagesTest extends BaseTest {

    @Test
    @Description("Valida que o endpoint /breed/{breed}/images retorna imagens válidas")
    void testBreedImages() {
        String breed = "hound";
        Response response =
                given()
                .when()
                    .get("/breed/" + breed + "/images")
                .then()
                    .statusCode(200)
                    .body("status", equalTo("success"))
                    .body("message", not(empty()))
                    .body("message[0]", containsString("https://images.dog.ceo/breeds/"))
                    .extract().response();

        System.out.println(response.prettyPrint());
    }
}
