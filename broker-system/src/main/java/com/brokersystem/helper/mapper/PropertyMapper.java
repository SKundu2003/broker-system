package com.brokersystem.helper.mapper;

import com.brokersystem.dto.response.property.PropertyResponse;
import com.brokersystem.entity.property.Property;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface PropertyMapper {

    @Mapping(source = "postedBy.name", target = "postedByName")
    @Mapping(source = "postedBy.id", target = "postedById")
    @Mapping(source = "property", target = "locationDisplay", qualifiedByName = "formatLocation")
    PropertyResponse toResponse(Property property);

    @Named("formatLocation")
    default String formatLocation(Property property) {
        if (property.getLocation() == null) {
            return "";
        }
        return property.getLocation().getAreaName() + ", " + property.getLocation().getCityName();
    }
}
