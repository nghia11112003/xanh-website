package com.nghia.hotelbooking.dto.response;

import com.nghia.hotelbooking.entity.RoomType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RoomResponse {

    private String roomId;

    private Integer roomNumber;

    private String status; // "Available", "Occupied", "Maintenance"

    private String description;

    private RoomTypeResponse roomType;

}
