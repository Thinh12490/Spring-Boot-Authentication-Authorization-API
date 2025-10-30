package com.thinh.demo.controller;

import com.nimbusds.jose.JOSEException;
import com.thinh.demo.dto.request.AuthenticationRequest;
import com.thinh.demo.dto.request.IntrospectRequest;
import com.thinh.demo.dto.request.LogoutRequest;
import com.thinh.demo.dto.request.RefreshRequest;
import com.thinh.demo.dto.response.ApiResponse;
import com.thinh.demo.dto.response.AuthenticationResponse;
import com.thinh.demo.dto.response.IntrospectResponse;
import com.thinh.demo.service.AuthenticationService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.ParseException;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AuthenticationController {
    AuthenticationService authenticationService;

    @PostMapping("/log-in")
    ResponseEntity<ApiResponse<AuthenticationResponse>> authenticate(@RequestBody AuthenticationRequest authenticationRequest) {
        return ResponseEntity.ok(ApiResponse.<AuthenticationResponse>builder()
                .code(1000)
                .result(authenticationService.authenticate(authenticationRequest))
                .build());
    }

    @PostMapping("/introspect")
    ResponseEntity<ApiResponse<IntrospectResponse>> authenticate(@RequestBody IntrospectRequest introspectRequest)
            throws ParseException, JOSEException {
        return ResponseEntity.ok(ApiResponse.<IntrospectResponse>builder()
                .code(1000)
                .result(authenticationService.introspect(introspectRequest))
                .build());
    }

    @PostMapping("/logout")
    ResponseEntity<ApiResponse<Void>> logout(@RequestBody LogoutRequest logoutRequest)
            throws ParseException, JOSEException {
        authenticationService.logout(logoutRequest);

        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .code(1000)
                .build());
    }

    @PostMapping("/refresh")
    ResponseEntity<ApiResponse<AuthenticationResponse>> authenticate(@RequestBody RefreshRequest request)
            throws ParseException, JOSEException {
        return ResponseEntity.ok(ApiResponse.<AuthenticationResponse>builder()
                .code(1000)
                .result(authenticationService.refreshToken(request))
                .build());
    }
}
