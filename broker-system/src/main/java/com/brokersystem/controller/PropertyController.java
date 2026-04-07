package com.brokersystem.controller;

import com.brokersystem.dto.request.property.PropertyCreateRequest;
import com.brokersystem.dto.response.property.PropertyResponse;
import com.brokersystem.service.auth.AuthService;
import com.brokersystem.service.property.PropertyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/properties")
@RequiredArgsConstructor
public class PropertyController {

    private final PropertyService propertyService;
    private final AuthService authService;

    @PostMapping
    public ResponseEntity<PropertyResponse> createProperty(
            @AuthenticationPrincipal String phone,
            @Valid @RequestBody PropertyCreateRequest request) {
        Long userId = authService.getUserIdByPhone(phone);
        return ResponseEntity.ok(propertyService.postProperty(userId, request));
    }
}
