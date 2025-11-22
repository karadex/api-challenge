package com.booker.utils;

import io.restassured.response.Response;

public class ResponseUtils {

    public static int getBookingIdFromBookingDetails(Response response) {
        return response.jsonPath().getInt("bookingid");
    }

    public static int getFirstBookingIdFromBookingsList(Response response) {
        return response.jsonPath().getInt("[0].bookingid");
    }

}
