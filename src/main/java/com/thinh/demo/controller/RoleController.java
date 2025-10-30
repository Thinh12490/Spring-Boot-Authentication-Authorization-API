package com.thinh.demo.controller;

import com.thinh.demo.dto.request.PermissionRequest;
import com.thinh.demo.dto.request.RoleRequest;
import com.thinh.demo.dto.response.ApiResponse;
import com.thinh.demo.dto.response.PermissionResponse;
import com.thinh.demo.dto.response.RoleResponse;
import com.thinh.demo.service.PermissionService;
import com.thinh.demo.service.RoleService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/roles")
@RequiredArgsConstructor
@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RoleController {
    RoleService roleService;

    @PostMapping
    ResponseEntity<ApiResponse<RoleResponse>> createPermission(@RequestBody RoleRequest request) {
        return ResponseEntity.ok(ApiResponse.<RoleResponse>builder()
                .code(1000)
                .result(roleService.createRole(request))
                .build());
    }

    @GetMapping
    ResponseEntity<ApiResponse<List<RoleResponse>>> getPermissions() {
        return ResponseEntity.ok(ApiResponse.<List<RoleResponse>>builder()
                .code(1000)
                .result(roleService.getAllRoles())
                .build());
    }

    @DeleteMapping("/{name}")
    ResponseEntity<ApiResponse<Void>> deletePermission(@PathVariable String name) {
        roleService.deleteRole(name);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .code(1000)
                .message("Role deleted successfully")
                .build());
    }
}
