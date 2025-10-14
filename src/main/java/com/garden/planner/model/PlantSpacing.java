package com.garden.planner.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlantSpacing {
    private double rowSpacing;  // in meters
    private double colSpacing;  // in meters
}
