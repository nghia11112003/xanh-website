package com.nghia.hotelbooking.controller;

import com.nghia.hotelbooking.dto.response.ApiResponse;
import com.nghia.hotelbooking.entity.Booking;
import com.nghia.hotelbooking.entity.Payment;
import com.nghia.hotelbooking.repository.BookingRepository;
import com.nghia.hotelbooking.repository.PaymentRepository;
import com.nghia.hotelbooking.service.PaymentService;
import com.nghia.hotelbooking.service.VnPayService;
import com.nghia.hotelbooking.util.VnPayUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.TreeMap;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/vnpay-callback")
    public ApiResponse<?> handleVnPayCallback(@RequestBody Map<String, String> params) {
        boolean success = paymentService.processVnPayCallback(params);

        if (success) {
            return ApiResponse.builder()
                    .code(1000)
                    .message("Payment success")
                    .result(null)
                    .build();
        } else {
            return ApiResponse.builder()
                    .code(2001)
                    .message("Payment failed or invalid signature")
                    .result(null)
                    .build();
        }
    }
}

