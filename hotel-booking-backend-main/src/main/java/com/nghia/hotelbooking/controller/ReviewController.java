package com.nghia.hotelbooking.controller;

import com.nghia.hotelbooking.dto.request.ReviewRequest;
import com.nghia.hotelbooking.dto.response.ApiResponse;
import com.nghia.hotelbooking.dto.response.ReviewResponse;
import com.nghia.hotelbooking.entity.Review;
import com.nghia.hotelbooking.entity.User;
import com.nghia.hotelbooking.exception.AppException;
import com.nghia.hotelbooking.exception.ErrorCode;
import com.nghia.hotelbooking.repository.UserRepository;
import com.nghia.hotelbooking.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;
    private final UserRepository userRepository;

    @PostMapping
    public ApiResponse<String> createReview(@RequestBody ReviewRequest request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        reviewService.createReview(user, request);
        return ApiResponse.<String>builder().result("success").build();
    }

    // ✅ Lấy review theo branchId
    @GetMapping("/branch/{branchId}")
    public ApiResponse<List<ReviewResponse>> getReviewsByBranch(@PathVariable String branchId) {
        List<ReviewResponse> reviews = reviewService.getReviewsByBranch(branchId);
        return ApiResponse.<List<ReviewResponse>>builder().result(reviews).build();
    }

    // ✅ Lấy review theo roomTypeId (nếu không truyền thì lấy tất cả)
    @GetMapping("/roomtype")
    public ApiResponse<List<ReviewResponse>> getReviewsByRoomType(@RequestParam(required = false) Long roomTypeId) {
        List<ReviewResponse> reviews = reviewService.getReviewsByRoomType(roomTypeId);
        return ApiResponse.<List<ReviewResponse>>builder().result(reviews).build();
    }

}

