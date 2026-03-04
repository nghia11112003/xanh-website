package com.nghia.hotelbooking.mapper;

import com.nghia.hotelbooking.dto.request.BookingTypeCreationRequest;
import com.nghia.hotelbooking.dto.request.BookingTypeUpdateRequest;
import com.nghia.hotelbooking.dto.response.BookingTypeResponse;
import com.nghia.hotelbooking.entity.BookingType;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface BookingTypeMapper {
    BookingType toBookingType(BookingTypeCreationRequest request);
    BookingTypeResponse toBookingTypeResponse(BookingType bookingType);
    void updateBookingType(@MappingTarget BookingType bookingType, BookingTypeUpdateRequest request);
}
