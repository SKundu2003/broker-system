package com.brokersystem.dto.request.agent;

import com.brokersystem.enums.ListingType;
import com.brokersystem.enums.PostType;
import com.brokersystem.enums.PropertyType;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AgentPostRequest {

    @NotNull(message = "Post type is required")
    private PostType postType;

    @NotNull(message = "Listing type is required")
    private ListingType listingType;

    @NotNull(message = "Property type is required")
    private PropertyType propertyType;

    @NotNull(message = "Location ID is required")
    private Long locationId;

    private String phone;

    private String budgetOrPrice;

    private String minimalDescription;
}
