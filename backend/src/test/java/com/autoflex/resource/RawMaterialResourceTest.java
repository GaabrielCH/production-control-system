package com.autoflex.resource;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
public class RawMaterialResourceTest {

    @Test
    public void testGetAllRawMaterials() {
        given()
                .when().get("/api/raw-materials")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON);
    }

    @Test
    public void testCreateRawMaterial() {
        String requestBody = """
                {
                    "name": "Test Material",
                    "stockQuantity": 500.00
                }
                """;

        given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when().post("/api/raw-materials")
                .then()
                .statusCode(201)
                .body("name", is("Test Material"))
                .body("stockQuantity", is(500.00f));
    }

    @Test
    public void testUpdateRawMaterial() {
        // Create
        String createBody = """
                {
                    "name": "Material A",
                    "stockQuantity": 100.00
                }
                """;

        Integer materialId = given()
                .contentType(ContentType.JSON)
                .body(createBody)
                .when().post("/api/raw-materials")
                .then()
                .statusCode(201)
                .extract().path("id");

        // Update
        String updateBody = """
                {
                    "name": "Material A Updated",
                    "stockQuantity": 150.00
                }
                """;

        given()
                .contentType(ContentType.JSON)
                .body(updateBody)
                .when().put("/api/raw-materials/" + materialId)
                .then()
                .statusCode(200)
                .body("name", is("Material A Updated"))
                .body("stockQuantity", is(150.00f));
    }

    @Test
    public void testDeleteRawMaterial() {
        String requestBody = """
                {
                    "name": "To Delete",
                    "stockQuantity": 50.00
                }
                """;

        Integer materialId = given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when().post("/api/raw-materials")
                .then()
                .statusCode(201)
                .extract().path("id");

        given()
                .when().delete("/api/raw-materials/" + materialId)
                .then()
                .statusCode(204);

        given()
                .when().get("/api/raw-materials/" + materialId)
                .then()
                .statusCode(404);
    }
}
