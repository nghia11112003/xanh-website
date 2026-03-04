package com.nghia.hotelbooking.mapper;

import com.nghia.hotelbooking.dto.request.RoomPhotoCreationRequest;
import com.nghia.hotelbooking.dto.response.RoomPhotoResponse;
import com.nghia.hotelbooking.entity.Room;
import com.nghia.hotelbooking.entity.RoomPhoto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoomPhotoMapper {
    RoomPhoto toRoomPhoto(RoomPhotoCreationRequest roomPhotoCreationRequest);

    RoomPhotoResponse  toRoomPhotoResponse(RoomPhoto  roomPhoto);
}