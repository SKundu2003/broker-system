package com.brokersystem.service.property;

import com.brokersystem.dto.request.property.PropertyCreateRequest;
import com.brokersystem.dto.response.property.PropertyResponse;
import com.brokersystem.entity.location.Location;
import com.brokersystem.entity.property.Property;
import com.brokersystem.entity.user.SavedProperty;
import com.brokersystem.entity.user.User;
import com.brokersystem.enums.ListingType;
import com.brokersystem.exceptions.BusinessException;
import com.brokersystem.helper.mapper.PropertyMapper;
import com.brokersystem.repository.LocationRepository;
import com.brokersystem.repository.PropertyRepository;
import com.brokersystem.repository.SavedPropertyRepository;
import com.brokersystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PropertyService {

    private final PropertyRepository propertyRepository;
    private final UserRepository userRepository;
    private final LocationRepository locationRepository;
    private final SavedPropertyRepository savedPropertyRepository;
    private final PropertyMapper propertyMapper;

    public List<PropertyResponse> getAllProperties() {
        return propertyRepository.findAll()
                .stream()
                .map(propertyMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public PropertyResponse postProperty(Long userId, PropertyCreateRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException("User not found", HttpStatus.NOT_FOUND));

        Location location = locationRepository.findById(request.getLocationId())
                .orElseThrow(() -> new BusinessException("Location not found", HttpStatus.NOT_FOUND));

        Property property = Property.builder()
                .postedBy(user)
                .title(request.getTitle())
                .location(location)
                .exactAddress(request.getExactAddress())
                .listingType(request.getListingType())
                .propertyType(request.getPropertyType())
                .price(request.getPrice())
                .description(request.getDescription())
                .build();

        Property savedProperty = propertyRepository.save(property);
        return propertyMapper.toResponse(savedProperty);
    }

    public List<PropertyResponse> searchProperties(Long locationId, ListingType listingType) {
        return propertyRepository.findByLocationIdAndListingTypeOrderByCreatedAtDesc(locationId, listingType)
                .stream()
                .map(propertyMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<PropertyResponse> getUserPostedProperties(Long userId) {
        return propertyRepository.findByPostedById(userId)
                .stream()
                .map(propertyMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public void toggleSavedProperty(Long userId, Long propertyId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException("User not found", HttpStatus.NOT_FOUND));

        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new BusinessException("Property not found", HttpStatus.NOT_FOUND));

        List<SavedProperty> savedProperties = savedPropertyRepository.findByUserId(userId);
        Optional<SavedProperty> existingSaved = savedProperties.stream()
                .filter(s -> s.getProperty().getId().equals(propertyId))
                .findFirst();

        if (existingSaved.isPresent()) {
            savedPropertyRepository.delete(existingSaved.get());
        } else {
            SavedProperty newSaved = SavedProperty.builder()
                    .user(user)
                    .property(property)
                    .build();
            savedPropertyRepository.save(newSaved);
        }
    }

    public List<PropertyResponse> getUserSavedProperties(Long userId) {
        return savedPropertyRepository.findByUserId(userId)
                .stream()
                .map(SavedProperty::getProperty)
                .map(propertyMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public PropertyResponse updateProperty(Long userId, Long propertyId, PropertyCreateRequest request) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new BusinessException("Property not found", HttpStatus.NOT_FOUND));

        if (!property.getPostedBy().getId().equals(userId)) {
            throw new BusinessException("You are not authorized to edit this property", HttpStatus.FORBIDDEN);
        }

        Location location = locationRepository.findById(request.getLocationId())
                .orElseThrow(() -> new BusinessException("Location not found", HttpStatus.NOT_FOUND));

        property.setTitle(request.getTitle());
        property.setLocation(location);
        property.setExactAddress(request.getExactAddress());
        property.setListingType(request.getListingType());
        property.setPropertyType(request.getPropertyType());
        property.setPrice(request.getPrice());
        property.setDescription(request.getDescription());

        Property updatedProperty = propertyRepository.save(property);
        return propertyMapper.toResponse(updatedProperty);
    }
}
