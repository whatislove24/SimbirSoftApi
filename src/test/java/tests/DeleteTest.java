package tests;

import api.BaseApiTest;
import dto.CreateRequest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class DeleteTest extends BaseApiTest {

    @Test
    void deleteEntityTest() {
        CreateRequest request = CreateRequest.builder()
                .title("delete title")
                .description("delete description")
                .verified(true)
                .build();

        String id = given()
                .spec(requestSpec)
                .body(request)
                .when()
                .post("/create")
                .then()
                .statusCode(200)
                .extract()
                .asString();

        assertNotNull(id);

        given()
                .spec(requestSpec)
                .when()
                .delete("/delete/" + id)
                .then()
                .log().all()
                .statusCode(204);
    }
}