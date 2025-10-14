package com.garden.planner.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CalculationResponse {
    private String plantName;
    private double rowSpacing;
    private double colSpacing;
    private int rows;
    private int columns;
    private int totalPlants;
    private Long layoutId;
    private List<String> recommendations;
}
