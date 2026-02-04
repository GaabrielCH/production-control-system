package com.autoflex.resource;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.Matchers.*;

@QuarkusTest
public class ProductResourceTest {

    @Test
    public void testGetAllProducts() {
        given()
                .when().get("/api/products")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON);
    }

    @Test
    public void testCreateProduct() {
        String requestBody = """
                {
                    "name": "Test Product",
                    "value": 100.50
                }
                """;

        given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when().post("/api/products")
                .then()
                .statusCode(201)
                .body("name", is("Test Product"))
                .body("value", is(100.50f));
    }

    @Test
    public void testGetProductById() {
        // First create a product
        String requestBody = """
                {
                    "name": "Sample Product",
                    "value": 50.00
                }
                """;

        Integer productId = given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when().post("/api/products")
                .then()
                .statusCode(201)
                .extract().path("id");

        // Then get it by ID
        given()
                .when().get("/api/products/" + productId)
                .then()
                .statusCode(200)
                .body("name", is("Sample Product"))
                .body("value", is(50.00f));
    }

    @Test
    public void testUpdateProduct() {
        // Create a product
        String createBody = """
                {
                    "name": "Original Name",
                    "value": 75.00
                }
                """;

        Integer productId = given()
                .contentType(ContentType.JSON)
                .body(createBody)
                .when().post("/api/products")
                .then()
                .statusCode(201)
                .extract().path("id");

        // Update it
        String updateBody = """
                {
                    "name": "Updated Name",
                    "value": 85.00
                }
                """;

        given()
                .contentType(ContentType.JSON)
                .body(updateBody)
                .when().put("/api/products/" + productId)
                .then()
                .statusCode(200)
                .body("name", is("Updated Name"))
                .body("value", is(85.00f));
    }

    @Test
    public void testDeleteProduct() {
        // Create a product
        String requestBody = """
                {
                    "name": "To Delete",
                    "value": 30.00
                }
                """;

        Integer productId = given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when().post("/api/products")
                .then()
                .statusCode(201)
                .extract().path("id");

        // Delete it
        given()
                .when().delete("/api/products/" + productId)
                .then()
                .statusCode(204);

        // Verify it's gone
        given()
                .when().get("/api/products/" + productId)
                .then()
                .statusCode(404);
    }
}
