package com.nghia.hotelbooking.mapper;

import com.nghia.hotelbooking.dto.request.PermissionCreationRequest;
import com.nghia.hotelbooking.dto.response.PermissionResponse;
import com.nghia.hotelbooking.entity.Permission;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PermissionMapper {
    Permission toPermission(PermissionCreationRequest request);
    PermissionResponse toPermissionResponse(Permission permission);
}
