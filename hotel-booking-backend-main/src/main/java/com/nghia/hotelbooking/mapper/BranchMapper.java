package com.nghia.hotelbooking.mapper;

import com.nghia.hotelbooking.dto.request.BranchCreationRequest;
import com.nghia.hotelbooking.dto.request.BranchUpdateRequest;
import com.nghia.hotelbooking.dto.response.BranchResponse;
import com.nghia.hotelbooking.entity.Branch;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.lang.annotation.Target;

@Mapper(componentModel = "spring")
public interface BranchMapper {
    Branch toBranch(BranchCreationRequest request);
    BranchResponse  toBranchResponse(Branch branch);

    @Mapping(target = "status", ignore = true) // không cho update status
    void updateBranch(@MappingTarget Branch branch, BranchUpdateRequest request);
}
