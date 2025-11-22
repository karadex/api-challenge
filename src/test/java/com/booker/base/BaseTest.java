package com.booker.base;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;

public class BaseTest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
    }

    public String getAuthToken() {
        return RestAssured
                .given()
                .contentType("application/json")
                .body("{\"username\":\"admin\", \"password\":\"password123\"}")
                .when()
                .post("/auth")
                .then()
                .statusCode(200)
                .extract().jsonPath().getString("token");
    }

}
