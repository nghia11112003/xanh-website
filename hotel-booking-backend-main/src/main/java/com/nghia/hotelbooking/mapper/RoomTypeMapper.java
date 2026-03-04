package com.nghia.hotelbooking.mapper;

import com.nghia.hotelbooking.dto.request.RoomTypeCreationRequest;
import com.nghia.hotelbooking.dto.request.RoomTypeUpdateRequest;
import com.nghia.hotelbooking.dto.response.RoomTypeResponse;
import com.nghia.hotelbooking.entity.RoomType;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = {BranchMapper.class})
public interface RoomTypeMapper {

    RoomType toRoomType(RoomTypeCreationRequest request);

    RoomTypeResponse toRoomTypeResponse(RoomType roomType);

    RoomType roomTypeUpdateRequesttoRoomType(RoomTypeUpdateRequest request);

    void updateRoomType(@MappingTarget RoomType roomType, RoomTypeUpdateRequest request);
}
