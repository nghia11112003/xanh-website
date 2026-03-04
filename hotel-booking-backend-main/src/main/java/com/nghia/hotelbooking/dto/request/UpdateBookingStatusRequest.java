package com.nghia.hotelbooking.dto.request;

import com.nghia.hotelbooking.enums.BookingStatus;
import lombok.Data;

@Data
public class UpdateBookingStatusRequest {
    private Long bookingId;
    private String status;
}