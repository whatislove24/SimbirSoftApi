package tests;

import api.BaseApiTest;
import dto.CreateRequest;
import dto.EntityResponse;
import org.junit.jupiter.api.Test;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.*;

public class GetAllTest extends BaseApiTest {

    @Test
    void getAllEntitiesTest() {

        CreateRequest request = CreateRequest.builder()
                .title("getAll title")
                .description("getAll description")
                .verified(true)
                .build();

        given()
                .spec(requestSpec)
                .body(request)
                .when()
                .post("/create")
                .then()
                .statusCode(200);

        List<EntityResponse> list = given()
                .spec(requestSpec)
                .when()
                .get("/getAll")
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .jsonPath()
                .getList("entity", EntityResponse.class);

        assertNotNull(list);
        assertFalse(list.isEmpty());
    }
}