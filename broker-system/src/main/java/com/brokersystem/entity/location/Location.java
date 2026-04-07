package com.brokersystem.entity.location;

import com.brokersystem.entity.common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "locations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Location extends BaseEntity {

    @Column(name = "city_name", nullable = false)
    private String cityName;

    @Column(name = "area_name", nullable = false)
    private String areaName;
}
