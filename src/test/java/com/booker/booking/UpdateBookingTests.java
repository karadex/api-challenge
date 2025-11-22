package com.booker.booking;

import com.booker.base.BaseTest;
import com.booker.pojo.booking.Booking;
import com.booker.pojo.booking.BookingDates;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static com.booker.factory.BookingFactory.createBookingData;
import static com.booker.factory.BookingFactory.createBookingDates;
import static org.testng.Assert.assertEquals;
import static com.booker.client.booking.BookingClient.*;
import static com.booker.utils.ResponseUtils.*;

public class UpdateBookingTests extends BaseTest {

    @Test
    public void partialBookingUpdateShouldReturnBookingDetails() {
        BookingDates dates = createBookingDates("2025-11-21", "2025-11-30");
        Booking booking = createBookingData("John", "Doe", 123, true, dates, "Breakfast");

        int bookingId = getBookingIdFromBookingDetails(createBooking(booking));

        String token = getAuthToken();

        String patchBody = "{ \"firstname\": \"Max\" }";

        Response response = partialUpdateBooking(bookingId, patchBody, token);

        assertEquals(response.statusCode(), 200);
        assertEquals(response.jsonPath().getString("firstname"), "Max");
    }

    @Test
    public void fullBookingUpdateShouldReturnBookingDetails() {
        BookingDates dates = createBookingDates("2025-12-01", "2025-12-10");
        Booking booking = createBookingData("Robert", "Doe", 456, true, dates, "Breakfast");

        int bookingId = getBookingIdFromBookingDetails(createBooking(booking));

        String token = getAuthToken();

        BookingDates newDates = createBookingDates("2026-01-01", "2026-01-10");
        Booking updatedBooking = createBookingData("Max", "Berg", 500, false, newDates, "Lunch");

        Response response = updateBooking(bookingId, updatedBooking, token);

        assertEquals(response.statusCode(), 200);
        assertEquals(response.jsonPath().getString("firstname"), updatedBooking.getFirstname());
        assertEquals(response.jsonPath().getString("lastname"), updatedBooking.getLastname());
        assertEquals(response.jsonPath().getInt("totalprice"), updatedBooking.getTotalprice());
        assertEquals(response.jsonPath().getBoolean("depositpaid"), updatedBooking.isDepositpaid());
        assertEquals(response.jsonPath().getString("bookingdates.checkin"), updatedBooking.getBookingdates().getCheckin());
        assertEquals(response.jsonPath().getString("bookingdates.checkout"), updatedBooking.getBookingdates().getCheckout());
        assertEquals(response.jsonPath().getString("additionalneeds"), updatedBooking.getAdditionalneeds());
    }

    @Test
    public void updateBookingWithoutTokenShouldReturnForbiddenStatusCode() {
        BookingDates dates = createBookingDates("2025-11-01", "2025-11-30");
        Booking booking = createBookingData("John", "Doe", 1000, true, dates, "Breakfast");
        int bookingId = getFirstBookingIdFromBookingsList(getBookings());

        Response response = updateBooking(bookingId, booking, null);

        assertEquals(response.statusCode(), 403);
    }

}
