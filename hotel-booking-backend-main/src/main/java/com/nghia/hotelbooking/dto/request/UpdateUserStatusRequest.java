package com.nghia.hotelbooking.dto.request;


import com.nghia.hotelbooking.enums.UserStatus;
import lombok.Data;

@Data
public class UpdateUserStatusRequest {
    private UserStatus status;
}
