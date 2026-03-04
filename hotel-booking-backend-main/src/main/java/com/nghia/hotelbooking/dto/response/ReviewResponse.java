package com.nghia.hotelbooking.dto.response;

import com.nghia.hotelbooking.entity.Booking;
import com.nghia.hotelbooking.entity.User;
import com.nghia.hotelbooking.repository.BookingRepository;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ReviewResponse {

    private Long reviewId;

    private UserResponse user;

    private BookingResponse booking;

    private Integer rating;

    private String comment;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
