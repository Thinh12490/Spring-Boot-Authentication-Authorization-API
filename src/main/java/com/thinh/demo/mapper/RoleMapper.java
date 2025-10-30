package com.thinh.demo.mapper;

import com.thinh.demo.dto.request.RoleRequest;
import com.thinh.demo.dto.response.RoleResponse;
import com.thinh.demo.entity.Role;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RoleMapper {
    @Mapping(target = "permissions", ignore = true)
    Role toRole(RoleRequest request);
    RoleResponse toRoleResponse(Role role);
    @Mapping(target = "permissions", ignore = true)
    void updateRole(@MappingTarget  Role role, RoleRequest request);
    List<RoleResponse> toRoleResponseList(List<Role> roles);
}
