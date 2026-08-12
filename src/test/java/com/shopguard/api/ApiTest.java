package com.shopguard.api;

import com.shopguard.utils.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class ApiTest {
    @BeforeAll
    public static void setUp() {
        RestAssured.baseURI = ConfigReader.get("api.base.url", "https://jsonplaceholder.typicode.com");
    }

    @Test
    public void TC_API_001_getResourceSuccessfully() {
        given()
                .when()
                .get("/posts/1")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("id", equalTo(1))
                .body("userId", equalTo(1));
    }

    @Test
    public void TC_API_002_verifyResponseBody() {
        given()
                .when()
                .get("/posts/1")
                .then()
                .statusCode(200)
                .body("title", not(isEmptyString()))
                .body("body", containsString("qui"));
    }

    @Test
    public void TC_API_003_postValidData() {
        given()
                .contentType(ContentType.JSON)
                .body("{\"title\":\"ShopGuard Test\",\"body\":\"Testing API automation\",\"userId\": 1}")
                .when()
                .post("/posts")
                .then()
                .statusCode(201)
                .body("title", equalTo("ShopGuard Test"))
                .body("userId", equalTo(1));
    }

    @Test
    public void TC_API_004_requestInvalidResource() {
        given()
                .when()
                .get("/posts/999999")
                .then()
                .statusCode(404);
    }

    @Test
    public void TC_API_005_validateJsonFields() {
        given()
                .when()
                .get("/users/1")
                .then()
                .statusCode(200)
                .body("address.zipcode", matchesRegex("\\d{5}-\\d{4}"))
                .body("company.name", equalTo("Romaguera-Crona"));
    }

    @Test
    public void TC_API_006_validateContentTypeAndResponseTime() {
        Response response = given()
                .when()
                .get("/posts");

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.contentType(), startsWith("application/json"));
        assertThat(response.time(), lessThan(2000L));
    }
}
