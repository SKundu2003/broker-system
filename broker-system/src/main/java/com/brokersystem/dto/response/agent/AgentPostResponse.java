package com.brokersystem.dto.response.agent;

import com.brokersystem.enums.ListingType;
import com.brokersystem.enums.PostType;
import com.brokersystem.enums.PropertyType;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AgentPostResponse {
    private Long id;
    private String postedByName;
    private PostType postType;
    private ListingType listingType;
    private PropertyType propertyType;
    private String locationDisplay; // "Area, City"
    private String phone;
    private String budgetOrPrice;
    private String minimalDescription;
    private LocalDateTime createdAt;
}
