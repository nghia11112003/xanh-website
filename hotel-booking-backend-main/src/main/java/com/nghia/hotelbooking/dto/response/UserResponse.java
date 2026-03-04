package com.nghia.hotelbooking.dto.response;

import com.nghia.hotelbooking.entity.Role;
import com.nghia.hotelbooking.enums.UserStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserResponse {

    //private String userId;

    private String fullName;

    private String email;

    private String phone;

    private LocalDateTime createdAt;

    //private String passwordHash;

    private Set<RoleResponse> roles;

    private String branchId;

    // ⭐ Trạng thái mới
    private UserStatus status;

}
