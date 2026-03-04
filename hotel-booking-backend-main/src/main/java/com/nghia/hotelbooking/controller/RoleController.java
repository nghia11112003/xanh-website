package com.nghia.hotelbooking.controller;

import com.nghia.hotelbooking.dto.request.PermissionCreationRequest;
import com.nghia.hotelbooking.dto.request.RoleCreationRequest;
import com.nghia.hotelbooking.dto.response.ApiResponse;
import com.nghia.hotelbooking.dto.response.PermissionResponse;
import com.nghia.hotelbooking.dto.response.RoleResponse;
import com.nghia.hotelbooking.entity.Role;
import com.nghia.hotelbooking.repository.RoleRepository;
import com.nghia.hotelbooking.service.PermissionService;
import com.nghia.hotelbooking.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/role")
public class RoleController {
    @Autowired
    RoleService roleService;

    @PostMapping()
    private ApiResponse<RoleResponse> create(@RequestBody RoleCreationRequest request){
        return  ApiResponse.<RoleResponse>builder()
                .result(roleService.create(request))
                .build();
    }

    @GetMapping()
    private ApiResponse<List<RoleResponse>> getAll(){
        return ApiResponse.<List<RoleResponse>>builder()
                .result(roleService.getAll())
                .build();
    }

    @DeleteMapping("/{id}")
    private ApiResponse<Void> delete(@PathVariable String id){
        roleService.delete(id);
        return ApiResponse.<Void>builder()
                .build();

    }
}
