package tests;

import dto.PatchRequest;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import api.BaseApiTest;
import dto.CreateRequest;
import dto.EntityResponse;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.*;

public class PatchTest extends BaseApiTest {
    @Disabled("PATCH endpoint crashes service with panic")
    @Test
    void patchEntityTest() {
        CreateRequest createRequest = CreateRequest.builder()
                .title("old title")
                .description("old description")
                .verified(false)
                .build();

        String id = given()
                .spec(requestSpec)
                .body(createRequest)
                .when()
                .post("/create")
                .then()
                .statusCode(200)
                .extract()
                .asString();

        PatchRequest patchRequest = PatchRequest.builder()
                .title("new title")
                .description("new description")
                .verified(true)
                .build();

        given()
                .spec(requestSpec)
                .body(patchRequest)
                .when()
                .patch("/patch/" + id)
                .then()
                .log().all()
                .statusCode(204);

        EntityResponse response = given()
                .spec(requestSpec)
                .when()
                .get("/get/" + id)
                .then()
                .statusCode(200)
                .extract()
                .as(EntityResponse.class);

        assertEquals(Integer.valueOf(id), response.id());
        assertEquals("new title", response.title());
        assertTrue(response.verified());
    }
}