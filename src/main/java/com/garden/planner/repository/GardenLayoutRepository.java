package com.garden.planner.repository;

import com.garden.planner.model.GardenLayout;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface GardenLayoutRepository extends JpaRepository<GardenLayout, Long> {
    List<GardenLayout> findByUserIdOrderByCreatedAtDesc(String userId);
}
