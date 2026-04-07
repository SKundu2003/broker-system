package com.brokersystem.entity.property;

import com.brokersystem.entity.common.BaseEntity;
import com.brokersystem.entity.location.Location;
import com.brokersystem.entity.user.User;
import com.brokersystem.enums.ListingType;
import com.brokersystem.enums.PropertyType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "properties")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Property extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "posted_by_id", nullable = false)
    private User postedBy;

    private String title;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "location_id", nullable = false)
    private Location location;

    @Column(name = "exact_address")
    private String exactAddress;

    @Enumerated(EnumType.STRING)
    @Column(name = "listing_type", nullable = false)
    private ListingType listingType;

    @Enumerated(EnumType.STRING)
    @Column(name = "property_type", nullable = false)
    private PropertyType propertyType;

    private BigDecimal price;

    @Column(length = 1000)
    private String description;
}
