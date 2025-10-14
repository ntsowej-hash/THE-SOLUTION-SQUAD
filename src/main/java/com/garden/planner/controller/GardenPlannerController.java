package com.garden.planner.controller;

import com.garden.planner.dto.CalculationRequest;
import com.garden.planner.dto.CalculationResponse;
import com.garden.planner.model.GardenLayout;
import com.garden.planner.service.GardenPlannerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/garden")
@CrossOrigin(origins = "*")
public class GardenPlannerController {
    
    @Autowired
    private GardenPlannerService gardenPlannerService;
    
    @PostMapping("/calculate")
    public ResponseEntity<CalculationResponse> calculateLayout(@RequestBody CalculationRequest request) {
        try {
            CalculationResponse response = gardenPlannerService.calculateLayout(request);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/layouts/{userId}")
    public ResponseEntity<List<GardenLayout>> getUserLayouts(@PathVariable String userId) {
        List<GardenLayout> layouts = gardenPlannerService.getUserLayouts(userId);
        return ResponseEntity.ok(layouts);
    }
    
    @GetMapping("/plants")
    public ResponseEntity<List<String>> getAvailablePlants() {
        List<String> plants = gardenPlannerService.getAvailablePlants();
        return ResponseEntity.ok(plants);
    }
    
    @GetMapping("/layout/{id}")
    public ResponseEntity<GardenLayout> getLayoutById(@PathVariable Long id) {
        GardenLayout layout = gardenPlannerService.getLayoutById(id);
        if (layout != null) {
            return ResponseEntity.ok(layout);
        }
        return ResponseEntity.notFound().build();
    }
}
