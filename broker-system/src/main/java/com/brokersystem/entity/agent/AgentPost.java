package com.brokersystem.entity.agent;

import com.brokersystem.entity.common.BaseEntity;
import com.brokersystem.entity.location.Location;
import com.brokersystem.entity.user.User;
import com.brokersystem.enums.ListingType;
import com.brokersystem.enums.PostType;
import com.brokersystem.enums.PropertyType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "agent_posts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AgentPost extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(name = "post_type", nullable = false)
    private PostType postType;

    @Enumerated(EnumType.STRING)
    @Column(name = "listing_type", nullable = false)
    private ListingType listingType;

    @Enumerated(EnumType.STRING)
    @Column(name = "property_type", nullable = false)
    private PropertyType propertyType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "location_id", nullable = false)
    private Location location;

    private String phone;

    @Column(name = "budget_or_price")
    private String budgetOrPrice;

    @Column(name = "minimal_description", length = 255)
    private String minimalDescription;
}
