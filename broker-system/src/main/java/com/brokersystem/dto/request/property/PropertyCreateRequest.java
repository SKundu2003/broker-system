package com.brokersystem.dto.request.property;

import com.brokersystem.enums.ListingType;
import com.brokersystem.enums.PropertyType;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PropertyCreateRequest {

    private String title;

    @NotNull(message = "Location ID is required")
    private Long locationId;

    private String exactAddress;

    @NotNull(message = "Listing type is required")
    private ListingType listingType;

    @NotNull(message = "Property type is required")
    private PropertyType propertyType;

    private BigDecimal price;

    private String description;
}
