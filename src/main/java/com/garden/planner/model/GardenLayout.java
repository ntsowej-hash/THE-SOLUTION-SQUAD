package com.garden.planner.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "garden_layouts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GardenLayout {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String userId;
    private String plantName;
    private double length;
    private double width;
    private double rowSpacing;
    private double colSpacing;
    private int rows;
    private int columns;
    private int totalPlants;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
