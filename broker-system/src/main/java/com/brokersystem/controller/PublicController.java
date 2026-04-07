package com.brokersystem.controller;

import com.brokersystem.dto.response.agent.AgentPostResponse;
import com.brokersystem.dto.response.location.LocationResponse;
import com.brokersystem.dto.response.property.PropertyResponse;
import com.brokersystem.enums.ListingType;
import com.brokersystem.enums.PostType;
import com.brokersystem.service.agent.AgentPostService;
import com.brokersystem.service.location.LocationService;
import com.brokersystem.service.property.PropertyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/public")
@RequiredArgsConstructor
public class PublicController {

    private final LocationService locationService;
    private final PropertyService propertyService;
    private final AgentPostService agentPostService;

    @GetMapping("/locations")
    public ResponseEntity<List<LocationResponse>> getLocations() {
        return ResponseEntity.ok(locationService.getAllLocations());
    }

    @GetMapping("/properties")
    public ResponseEntity<List<PropertyResponse>> getAllProperties() {
        return ResponseEntity.ok(propertyService.getAllProperties());
    }

    @GetMapping("/properties/search")
    public ResponseEntity<List<PropertyResponse>> searchProperties(
            @RequestParam Long locationId,
            @RequestParam ListingType listingType) {
        return ResponseEntity.ok(propertyService.searchProperties(locationId, listingType));
    }

    @GetMapping("/agent-posts")
    public ResponseEntity<List<AgentPostResponse>> getAgentPosts(
            @RequestParam(required = false) PostType postType) {
        return ResponseEntity.ok(agentPostService.getAllPosts(postType));
    }
}
