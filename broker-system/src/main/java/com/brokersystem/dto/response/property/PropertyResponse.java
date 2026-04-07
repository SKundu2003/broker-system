package com.brokersystem.dto.response.property;

import com.brokersystem.enums.ListingType;
import com.brokersystem.enums.PropertyType;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PropertyResponse {
    private Long id;
    private String title;
    private String postedByName;
    private Long postedById;
    private String locationDisplay; // "Area, City"
    private String exactAddress;
    private ListingType listingType;
    private PropertyType propertyType;
    private BigDecimal price;
    private String description;
    private LocalDateTime createdAt;
}
