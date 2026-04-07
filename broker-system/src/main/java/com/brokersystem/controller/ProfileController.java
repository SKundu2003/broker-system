package com.brokersystem.controller;

import com.brokersystem.dto.request.property.PropertyCreateRequest;
import com.brokersystem.dto.response.property.PropertyResponse;
import com.brokersystem.service.auth.AuthService;
import com.brokersystem.service.property.PropertyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final PropertyService propertyService;
    private final AuthService authService;

    @GetMapping("/properties")
    public ResponseEntity<List<PropertyResponse>> getMyProperties(@AuthenticationPrincipal String phone) {
        Long userId = authService.getUserIdByPhone(phone);
        return ResponseEntity.ok(propertyService.getUserPostedProperties(userId));
    }

    @PostMapping("/properties")
    public ResponseEntity<PropertyResponse> postProperty(
            @AuthenticationPrincipal String phone,
            @Valid @RequestBody PropertyCreateRequest request) {
        Long userId = authService.getUserIdByPhone(phone);
        return ResponseEntity.ok(propertyService.postProperty(userId, request));
    }

    @PutMapping("/properties/{id}")
    public ResponseEntity<PropertyResponse> updateProperty(
            @AuthenticationPrincipal String phone,
            @PathVariable Long id,
            @Valid @RequestBody PropertyCreateRequest request) {
        Long userId = authService.getUserIdByPhone(phone);
        return ResponseEntity.ok(propertyService.updateProperty(userId, id, request));
    }

    @GetMapping("/saved")
    public ResponseEntity<List<PropertyResponse>> getSavedProperties(@AuthenticationPrincipal String phone) {
        Long userId = authService.getUserIdByPhone(phone);
        return ResponseEntity.ok(propertyService.getUserSavedProperties(userId));
    }

    @PostMapping("/saved/{propertyId}")
    public ResponseEntity<Void> toggleSavedProperty(
            @AuthenticationPrincipal String phone,
            @PathVariable Long propertyId) {
        Long userId = authService.getUserIdByPhone(phone);
        propertyService.toggleSavedProperty(userId, propertyId);
        return ResponseEntity.ok().build();
    }
}
