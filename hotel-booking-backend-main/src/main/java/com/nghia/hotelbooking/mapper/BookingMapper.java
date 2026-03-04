package com.nghia.hotelbooking.mapper;

import com.nghia.hotelbooking.dto.request.BookingCreationRequest;
import com.nghia.hotelbooking.dto.response.BookingResponse;
import com.nghia.hotelbooking.entity.Booking;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BookingMapper {

    @Mapping(source = "user.userId", target = "userId")
    @Mapping(source = "roomType.id", target = "roomTypeId")
    @Mapping(source = "bookingType.id", target = "bookingTypeId")
    @Mapping(source = "room.roomId", target = "roomId")
    BookingResponse toResponse(Booking booking);

    Booking toEntity(BookingCreationRequest request);

}
