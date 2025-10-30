package com.thinh.demo.controller;

import com.thinh.demo.dto.request.PermissionRequest;
import com.thinh.demo.dto.response.ApiResponse;
import com.thinh.demo.dto.response.PermissionResponse;
import com.thinh.demo.service.PermissionService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/permissions")
@RequiredArgsConstructor
@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class PermissionController {
    PermissionService permissionService;

    @PostMapping
    ResponseEntity<ApiResponse<PermissionResponse>> createPermission(@RequestBody PermissionRequest permissionRequest) {
        return ResponseEntity.ok(ApiResponse.<PermissionResponse>builder()
                .code(1000)
                .result(permissionService.createPermission(permissionRequest))
                .build());
    }

    @GetMapping
    ResponseEntity<ApiResponse<List<PermissionResponse>>> getPermissions() {
        return ResponseEntity.ok(ApiResponse.<List<PermissionResponse>>builder()
                .code(1000)
                .result(permissionService.getAllPermissions())
                .build());
    }

    @DeleteMapping("/{name}")
    ResponseEntity<ApiResponse<Void>> deletePermission(@PathVariable String name) {
        permissionService.deletePermission(name);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .code(1000)
                .message("Permission deleted successfully")
                .build());
    }
}
