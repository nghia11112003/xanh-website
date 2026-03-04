package com.nghia.hotelbooking.service;

import com.nghia.hotelbooking.dto.request.RoomCreationRequest;
import com.nghia.hotelbooking.dto.request.RoomUpdateRequest;
import com.nghia.hotelbooking.dto.request.StatusUpdateRequest;
import com.nghia.hotelbooking.dto.response.RoomResponse;
import com.nghia.hotelbooking.entity.Branch;
import com.nghia.hotelbooking.entity.Room;
import com.nghia.hotelbooking.entity.RoomType;
import com.nghia.hotelbooking.exception.AppException;
import com.nghia.hotelbooking.exception.ErrorCode;
import com.nghia.hotelbooking.mapper.RoomMapper;
import com.nghia.hotelbooking.repository.BranchRepository;
import com.nghia.hotelbooking.repository.RoomRepository;
import com.nghia.hotelbooking.repository.RoomTypeRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class RoomService {

    @Autowired
    RoomRepository roomRepository;

    @Autowired
    RoomMapper roomMapper;

    @Autowired
    RoomTypeRepository roomTypeRepository;

    @Autowired
    BranchRepository branchRepository;


    public RoomResponse createRoom(RoomCreationRequest  roomCreationRequest) {

        RoomType roomType = roomTypeRepository.findById(roomCreationRequest.getRoomTypeId())
                .orElseThrow(() -> new AppException(ErrorCode.ROOM_TYPE_NOT_FOUND));

        Branch branch = roomType.getBranch();

        // ✅ Kiểm tra trùng số phòng trong cùng Branch
        if (roomRepository.existsByRoomNumberAndBranch(roomCreationRequest.getRoomNumber(), branch)) {
            throw new AppException(ErrorCode.ROOM_NUMBER_ALREADY_EXISTS);
        }

        Room room = roomMapper.toRoom(roomCreationRequest);
        room.setRoomType(roomType);

        Room saved = roomRepository.save(room);

        return roomMapper.toRoomResponse(saved);

    }

    public List<RoomResponse> getAll() {
        List<Room> rooms = roomRepository.findAll();
        return roomMapper.toRoomResponseList(rooms);
    }

    public String deleteRoom(String id) {
        Room room = roomRepository.findById(id).orElseThrow(() ->  new AppException(ErrorCode.ROOM_NOT_FOUND));

        try {
            roomRepository.delete(room);
        }catch (Exception e){
            throw new AppException(ErrorCode.ROOM_DELETE_FAILED);
        }

        return "Room has been deleted";
    }

    public RoomResponse update(String id, RoomUpdateRequest roomUpdateRequest){

        Room room = roomRepository.findById(id).orElseThrow(() ->  new AppException(ErrorCode.ROOM_NOT_FOUND));

        RoomType roomType = roomTypeRepository.findById(roomUpdateRequest.getRoomTypeId())
                .orElseThrow(() ->  new AppException(ErrorCode.ROOM_TYPE_NOT_FOUND));

        try {

            roomMapper.updateRoom(room, roomUpdateRequest);
            room.setRoomType(roomType);
            Room saved = roomRepository.save(room);
            return  roomMapper.toRoomResponse(saved);

        }catch (Exception e){
            throw new AppException(ErrorCode.ROOM_UPDATE_FAILED);
        }
    }

    public RoomResponse setRoomStatus(StatusUpdateRequest request, String id) {

        // "Available", "Occupied", "Maintenance"
        Room room =  roomRepository.findById(id).orElseThrow(() ->  new AppException(ErrorCode.ROOM_NOT_FOUND));

        String status = request.getStatus();

        if(status.equals("Available") || status.equals("Occupied") || status.equals("Maintenance")){

            room.setStatus(status);
            Room saved = roomRepository.save(room);
            return  roomMapper.toRoomResponse(saved);

        }else {
            throw new AppException(ErrorCode.ROOM_STATUS_INVALID);
        }
    }

    public RoomResponse getRoom(String id) {
        return roomMapper.toRoomResponse(roomRepository.findById(id)
                .orElseThrow(() ->  new AppException(ErrorCode.ROOM_NOT_FOUND)));
    }

    public List<RoomResponse> getRoomsByRoomType(Long roomTypeId) {

        // Kiểm tra room type có tồn tại không
        roomTypeRepository.findById(roomTypeId)
                .orElseThrow(() -> new AppException(ErrorCode.ROOM_TYPE_NOT_FOUND));

        List<Room> rooms = roomRepository.findByRoomTypeIdOrderByRoomNumberDesc(roomTypeId);

        return roomMapper.toRoomResponseList(rooms);
    }

    public List<RoomResponse> getRoomsByBranchId(String branchId) {
        // Kiểm tra branch có tồn tại không
        branchRepository.findById(branchId)
                .orElseThrow(() -> new AppException(ErrorCode.BRANCH_NOT_FOUND));

        List<Room> rooms = roomRepository.findByRoomTypeBranchIdOrderByRoomNumberDesc(branchId);
        return roomMapper.toRoomResponseList(rooms);
    }
}
