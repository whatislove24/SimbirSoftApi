package tests;

import api.BaseApiTest;
import dto.CreateRequest;
import dto.EntityResponse;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.*;

public class GetByIdTest extends BaseApiTest {

    @Test
    void getEntityByIdTest() {
        CreateRequest request = CreateRequest.builder()
                .title("get by id title")
                .description("get by id description")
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

        EntityResponse response = given()
                .spec(requestSpec)
                .when()
                .get("/get/" + id)
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .as(EntityResponse.class);

        assertNotNull(response);
        assertEquals(Integer.valueOf(id), response.id());
        assertEquals("get by id title", response.title());
        assertTrue(response.verified());
    }
}