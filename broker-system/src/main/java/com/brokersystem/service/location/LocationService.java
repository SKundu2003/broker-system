package com.brokersystem.service.location;

import com.brokersystem.dto.response.location.LocationResponse;
import com.brokersystem.repository.LocationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LocationService {

    private final LocationRepository locationRepository;

    public List<LocationResponse> getAllLocations() {
        return locationRepository.findAll().stream()
                .map(location -> LocationResponse.builder()
                        .id(location.getId())
                        .cityName(location.getCityName())
                        .areaName(location.getAreaName())
                        .build())
                .collect(Collectors.toList());
    }
}
