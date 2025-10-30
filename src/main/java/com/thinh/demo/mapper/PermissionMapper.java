package com.thinh.demo.mapper;

import com.thinh.demo.dto.request.PermissionRequest;
import com.thinh.demo.dto.response.PermissionResponse;
import com.thinh.demo.entity.Permission;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PermissionMapper {
    Permission toPermission(PermissionRequest request);
    PermissionResponse toPermissionResponse(Permission permission);
    void updatePermission(@MappingTarget  Permission permission, PermissionRequest request);
    List<PermissionResponse> toPermissionResponseList(List<Permission> permissions);
}
