package com.booker.auth;

import com.booker.base.BaseTest;
import com.booker.pojo.auth.Authentication;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.testng.Assert.*;
import static com.booker.client.auth.AuthenticationClient.*;

public class AuthenticationTests extends BaseTest {

    @Test
    public void validCredentialsShouldReturnToken() {
        Authentication validAuth = Authentication.builder()
                .username("admin")
                .password("password123")
                .build();

        Response response = login(validAuth);

        assertEquals(response.statusCode(), 200);
        String token = response.jsonPath().getString("token");
        assertNotNull(token, "Token should not be null");
    }

    @Test
    public void invalidCredentialsShouldReturnErrorMsg() {
        Authentication invalidAuth = Authentication.builder()
                .username("invalidUser")
                .password("invalidPass")
                .build();

        Response response = login(invalidAuth);

        assertEquals(response.statusCode(), 200);
        String reason = response.jsonPath().getString("reason");
        assertEquals(reason, "Bad credentials");
    }

}
