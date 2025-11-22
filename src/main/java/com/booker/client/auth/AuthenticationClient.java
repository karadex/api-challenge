package com.booker.client.auth;

import com.booker.pojo.auth.Authentication;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class AuthenticationClient {

    public static Response login(Authentication authentication) {
        return given()
                .contentType(ContentType.JSON)
                .body(authentication)
                .when()
                .post("/auth")
                .then()
                .extract().response();
    }

}
