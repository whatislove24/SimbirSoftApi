package tests;

import api.BaseApiTest;
import dto.CreateRequest;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static io.restassured.RestAssured.given;


public class CreateTest extends BaseApiTest {

    @Test
    void createEntityTest() {
        CreateRequest request = CreateRequest.builder()
                .title("test title")
                .description("test description")
                .verified(true)
                .build();

        String id = given()
                .spec(requestSpec)
                .body(request)
                .when()
                .post("/create")
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .asString();

        assertNotNull(id);
    }
}