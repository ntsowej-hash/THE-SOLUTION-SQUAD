package com.garden.planner.repository;

import com.garden.planner.model.ChatMessageEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ChatMessageRepository extends JpaRepository<ChatMessageEntity, Long> {
    // Get recent messages (last 100)
    List<ChatMessageEntity> findTop100ByOrderByCreatedAtDesc();
    
    // Get messages after a specific time
    List<ChatMessageEntity> findByCreatedAtAfterOrderByCreatedAtAsc(LocalDateTime dateTime);
    
    // Get all messages ordered by creation time
    List<ChatMessageEntity> findAllByOrderByCreatedAtAsc();
}
