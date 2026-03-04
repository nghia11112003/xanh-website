package com.nghia.hotelbooking.mapper;

import com.nghia.hotelbooking.dto.request.RoleCreationRequest;
import com.nghia.hotelbooking.dto.response.RoleResponse;
import com.nghia.hotelbooking.entity.Role;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RoleMapper {

    @Mapping(target = "permissions", ignore = true)
    Role toRole(RoleCreationRequest request);

    RoleResponse toRoleResponse(Role role);


}
