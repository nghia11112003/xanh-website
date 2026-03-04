package com.nghia.hotelbooking.mapper;

import com.nghia.hotelbooking.dto.request.RoomCreationRequest;
import com.nghia.hotelbooking.dto.request.RoomUpdateRequest;
import com.nghia.hotelbooking.dto.response.RoomResponse;
import com.nghia.hotelbooking.entity.Room;
import com.nghia.hotelbooking.repository.RoomRepository;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RoomMapper {
    Room toRoom(RoomCreationRequest roomCreationRequest);

    RoomResponse  toRoomResponse(Room room);

    List<RoomResponse> toRoomResponseList(List<Room> rooms);

    void updateRoom(@MappingTarget Room room, RoomUpdateRequest roomUpdateRequest);
}
