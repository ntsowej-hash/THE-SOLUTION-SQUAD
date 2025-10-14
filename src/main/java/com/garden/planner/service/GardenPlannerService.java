package com.garden.planner.service;

import com.garden.planner.dto.CalculationRequest;
import com.garden.planner.dto.CalculationResponse;
import com.garden.planner.model.GardenLayout;
import com.garden.planner.model.PlantSpacing;
import com.garden.planner.repository.GardenLayoutRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class GardenPlannerService {
    
    @Autowired
    private GardenLayoutRepository layoutRepository;
    
    private final Map<String, PlantSpacing> plantDatabase;
    
    public GardenPlannerService() {
        // Initialize plant database with spacing information
        plantDatabase = new HashMap<>();
        plantDatabase.put("spinach", new PlantSpacing(0.30, 0.30));
        plantDatabase.put("carrot", new PlantSpacing(0.25, 0.10));
        plantDatabase.put("cabbage", new PlantSpacing(0.45, 0.45));
        plantDatabase.put("tomato", new PlantSpacing(0.50, 0.60));
        plantDatabase.put("onion", new PlantSpacing(0.15, 0.10));
    }
    
    public CalculationResponse calculateLayout(CalculationRequest request) {
        String plantName = request.getPlantName().toLowerCase();
        
        if (!plantDatabase.containsKey(plantName)) {
            throw new IllegalArgumentException("Plant not found in database");
        }
        
        PlantSpacing spacing = plantDatabase.get(plantName);
        
        // Calculate rows and columns
        int rows = (int) Math.floor(request.getLength() / spacing.getRowSpacing());
        int cols = (int) Math.floor(request.getWidth() / spacing.getColSpacing());
        int totalPlants = rows * cols;
        
        // Save layout to database
        GardenLayout layout = new GardenLayout();
        layout.setUserId(request.getUserId());
        layout.setPlantName(plantName);
        layout.setLength(request.getLength());
        layout.setWidth(request.getWidth());
        layout.setRowSpacing(spacing.getRowSpacing());
        layout.setColSpacing(spacing.getColSpacing());
        layout.setRows(rows);
        layout.setColumns(cols);
        layout.setTotalPlants(totalPlants);
        
        GardenLayout savedLayout = layoutRepository.save(layout);
        
        // Generate recommendations
        List<String> recommendations = generateRecommendations(plantName, request.getLength(), request.getWidth(), totalPlants);
        
        // Create response
        CalculationResponse response = new CalculationResponse();
        response.setPlantName(plantName);
        response.setRowSpacing(spacing.getRowSpacing());
        response.setColSpacing(spacing.getColSpacing());
        response.setRows(rows);
        response.setColumns(cols);
        response.setTotalPlants(totalPlants);
        response.setLayoutId(savedLayout.getId());
        response.setRecommendations(recommendations);
        
        return response;
    }
    
    private List<String> generateRecommendations(String plantName, double length, double width, int totalPlants) {
        List<String> recommendations = new ArrayList<>();
        double area = length * width;
        
        // Plant-specific recommendations
        switch (plantName) {
            case "spinach":
                recommendations.add("🌱 Spinach grows best in cool weather (15-20°C)");
                recommendations.add("💧 Water regularly to keep soil moist but not waterlogged");
                recommendations.add("☀️ Prefers partial shade in hot climates");
                if (totalPlants > 100) {
                    recommendations.add("📊 Large garden! Consider succession planting every 2 weeks");
                }
                break;
            case "carrot":
                recommendations.add("🥕 Carrots need loose, well-drained soil free of rocks");
                recommendations.add("💧 Keep soil consistently moist during germination");
                recommendations.add("⏰ Harvest in 60-80 days depending on variety");
                if (area > 10) {
                    recommendations.add("🌾 Consider companion planting with onions to deter pests");
                }
                break;
            case "cabbage":
                recommendations.add("🥬 Cabbage prefers cool weather and full sun");
                recommendations.add("💧 Requires consistent watering (1-1.5 inches per week)");
                recommendations.add("🐛 Watch for cabbage worms and use row covers if needed");
                recommendations.add("🌱 Add compost or fertilizer for best head development");
                break;
            case "tomato":
                recommendations.add("🍅 Tomatoes need full sun (6-8 hours daily)");
                recommendations.add("💧 Water deeply but infrequently to encourage deep roots");
                recommendations.add("🎋 Provide stakes or cages for support");
                recommendations.add("✂️ Prune suckers for better fruit production");
                if (totalPlants < 20) {
                    recommendations.add("💡 Consider adding more plants - tomatoes are highly productive!");
                }
                break;
            case "onion":
                recommendations.add("🧅 Onions prefer full sun and well-drained soil");
                recommendations.add("💧 Water regularly during bulb formation");
                recommendations.add("🌱 Plant in early spring for summer harvest");
                recommendations.add("📏 Stop watering when tops fall over to cure bulbs");
                break;
        }
        
        // General recommendations based on garden size
        if (area < 5) {
            recommendations.add("📐 Small garden detected - perfect for beginners!");
        } else if (area > 20) {
            recommendations.add("📐 Large garden! Consider installing drip irrigation");
        }
        
        return recommendations;
    }
    
    public List<GardenLayout> getUserLayouts(String userId) {
        return layoutRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }
    
    public List<String> getAvailablePlants() {
        return new ArrayList<>(plantDatabase.keySet());
    }
    
    public GardenLayout getLayoutById(Long id) {
        return layoutRepository.findById(id).orElse(null);
    }
}
