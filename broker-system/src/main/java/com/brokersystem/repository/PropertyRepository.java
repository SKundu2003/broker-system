package com.brokersystem.repository;

import com.brokersystem.entity.property.Property;
import com.brokersystem.enums.ListingType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PropertyRepository extends JpaRepository<Property, Long> {
    List<Property> findByLocationIdAndListingTypeOrderByCreatedAtDesc(Long locationId, ListingType listingType);
    List<Property> findByPostedById(Long userId);
}
