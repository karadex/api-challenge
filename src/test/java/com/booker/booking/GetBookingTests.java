package com.booker.booking;

import com.booker.base.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.testng.Assert.*;
import static com.booker.client.booking.BookingClient.*;
import static com.booker.utils.ResponseUtils.*;

public class GetBookingTests extends BaseTest {

    @Test
    public void getAllBookingsShouldReturnListOfBookingIds() {
        Response response = getBookings();

        assertEquals(response.statusCode(), 200);
        assertFalse(response.jsonPath().getList("").isEmpty(), "Booking list should not be empty");
    }

    @Test
    public void getBookingByIdShouldReturnBookingDetails() {
        int bookingId = getFirstBookingIdFromBookingsList(getBookings());

        Response response = getBooking(bookingId);

        assertEquals(response.statusCode(), 200);
        assertNotNull(response.jsonPath().getString("firstname"));
        assertNotNull(response.jsonPath().getString("lastname"));
        assertNotNull(response.jsonPath().getString("totalprice"));
        assertNotNull(response.jsonPath().getString("depositpaid"));
        assertNotNull(response.jsonPath().getString("bookingdates"));
        assertNotNull(response.jsonPath().getString("bookingdates.checkin"));
        assertNotNull(response.jsonPath().getString("bookingdates.checkout"));
    }

}
