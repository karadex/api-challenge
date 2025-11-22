package com.booker.booking;

import com.booker.base.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static com.booker.client.booking.BookingClient.*;
import static com.booker.utils.ResponseUtils.*;
import static org.testng.Assert.assertEquals;

public class DeleteBookingTests extends BaseTest {

    @Test
    public void deleteBookingShouldReturnSuccessStatusCode() {
        int bookingId = getFirstBookingIdFromBookingsList(getBookings());

        String token = getAuthToken();

        Response response = deleteBooking(bookingId, token);

        assertEquals(response.statusCode(), 201);
    }

    @Test
    public void deleteBookingWithoutTokenShouldReturnForbiddenStatusCode() {
        int bookingId = getFirstBookingIdFromBookingsList(getBookings());

        Response response = deleteBooking(bookingId, null);

        assertEquals(response.statusCode(), 403);
    }

}
