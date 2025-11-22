package com.booker.booking;

import com.booker.base.BaseTest;
import com.booker.pojo.booking.Booking;
import com.booker.pojo.booking.BookingDates;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.testng.Assert.*;
import static com.booker.factory.BookingFactory.*;
import static com.booker.client.booking.BookingClient.*;

public class CreateBookingTests extends BaseTest {

    @Test
    public void createBookingShouldReturnCreatedBookingDetails() {
        BookingDates dates = createBookingDates("2025-11-21", "2025-11-30");
        Booking booking = createBookingData("John", "Doe", 123, true, dates, "Breakfast");

        Response response = createBooking(booking);

        assertEquals(response.statusCode(), 200);
        assertTrue(response.jsonPath().getInt("bookingid") > 0, "Booking ID should be greater than 0");
        assertEquals(response.jsonPath().getString("booking.firstname"), booking.getFirstname());
        assertEquals(response.jsonPath().getString("booking.lastname"), booking.getLastname());
        assertEquals(response.jsonPath().getInt("booking.totalprice"), booking.getTotalprice());
        assertEquals(response.jsonPath().getBoolean("booking.depositpaid"), booking.isDepositpaid());
        assertEquals(response.jsonPath().getString("booking.bookingdates.checkin"), booking.getBookingdates().getCheckin());
        assertEquals(response.jsonPath().getString("booking.bookingdates.checkout"), booking.getBookingdates().getCheckout());
        assertEquals(response.jsonPath().getString("booking.additionalneeds"), booking.getAdditionalneeds());
    }

}
