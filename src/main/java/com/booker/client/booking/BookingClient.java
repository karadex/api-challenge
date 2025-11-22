package com.booker.client.booking;

import com.booker.pojo.booking.Booking;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class BookingClient {

    public static Response createBooking(Booking booking) {
        return given()
                .contentType(ContentType.JSON)
                .body(booking)
                .when()
                .post("/booking")
                .then()
                .extract().response();
    }

    public static Response updateBooking(int bookingId, Booking booking, String token) {
        return given()
                .contentType(ContentType.JSON)
                .cookie("token", token)
                .body(booking)
                .when()
                .put("/booking/" + bookingId)
                .then()
                .extract().response();
    }

    public static Response partialUpdateBooking(int bookingId, String payload, String token) {
        return given()
                .contentType(ContentType.JSON)
                .cookie("token", token)
                .body(payload)
                .when()
                .patch("/booking/" + bookingId)
                .then()
                .extract().response();
    }

    public static Response getBookings() {
        return given()
                .when()
                .get("/booking")
                .then()
                .extract().response();
    }

    public static Response getBooking(int bookingId) {
        return given()
                .when()
                .get("/booking/" + bookingId)
                .then()
                .extract().response();
    }

    public static Response deleteBooking(int bookingId, String token) {
        return given()
                .cookie("token", token)
                .when()
                .delete("/booking/" + bookingId)
                .then()
                .extract().response();
    }

}
