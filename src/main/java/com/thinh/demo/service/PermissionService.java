package com.thinh.demo.service;

import com.thinh.demo.dto.request.PermissionRequest;
import com.thinh.demo.dto.response.PermissionResponse;
import com.thinh.demo.entity.Permission;
import com.thinh.demo.mapper.PermissionMapper;
import com.thinh.demo.repository.PermissionRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.mapstruct.MappingTarget;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class PermissionService {
    PermissionRepository permissionRepository;
    PermissionMapper permissionMapper;

    public PermissionResponse createPermission(PermissionRequest permissionRequest) {
//        if (permissionRepository.existsByUsername(permissionRequest.getName())) {
//            throw new AppException(ErrorCode.USER_EXISTED);
//        }

        Permission permission = permissionMapper.toPermission(permissionRequest);

        return permissionMapper.toPermissionResponse(permissionRepository.save(permission));
    }

    public List<PermissionResponse> getAllPermissions() {
        return permissionMapper.toPermissionResponseList(permissionRepository.findAll());
    }

    public void deletePermission(String name) {
        permissionRepository.deleteById(name);
    }
}
