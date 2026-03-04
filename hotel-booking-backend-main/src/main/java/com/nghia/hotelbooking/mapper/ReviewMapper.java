package com.nghia.hotelbooking.mapper;

import com.nghia.hotelbooking.dto.response.ReviewResponse;
import com.nghia.hotelbooking.entity.Review;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ReviewMapper {
    ReviewResponse toReviewResponse(Review review);
    List<ReviewResponse> toReviewResponseList(List<Review> reviews);
}
