package com.booker.factory;

import com.booker.pojo.booking.Booking;
import com.booker.pojo.booking.BookingDates;

public class BookingFactory {

    public static BookingDates createBookingDates(String checkIn, String checkOut) {
        return BookingDates.builder()
                .checkin(checkIn)
                .checkout(checkOut)
                .build();
    }

    public static Booking createBookingData(String firstName,
                                            String lastName,
                                            int totalPrice,
                                            boolean depositPaid,
                                            BookingDates dates,
                                            String additionalNeeds) {
        return Booking.builder()
                .firstname(firstName)
                .lastname(lastName)
                .totalprice(totalPrice)
                .depositpaid(depositPaid)
                .bookingdates(dates)
                .additionalneeds(additionalNeeds)
                .build();
    }

}
