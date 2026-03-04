package com.nghia.hotelbooking.mapper;

import com.nghia.hotelbooking.dto.request.AdminCreateUserRequest;
import com.nghia.hotelbooking.dto.request.UserCreationRequest;
import com.nghia.hotelbooking.dto.response.UserResponse;
import com.nghia.hotelbooking.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(UserCreationRequest request);

    @Mapping(target = "branchId", source = "branch.id")
    UserResponse toUserResponse(User  user);

    // ⭐ Thêm method mới để map từ AdminCreateUserRequest → User
    @Mapping(target = "roles", ignore = true)
    @Mapping(target = "branch", ignore = true)
    User toUser(AdminCreateUserRequest request);
}
