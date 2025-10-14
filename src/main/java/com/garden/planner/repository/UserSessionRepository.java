package com.garden.planner.repository;

import com.garden.planner.model.UserSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserSessionRepository extends JpaRepository<UserSession, Long> {
    List<UserSession> findByUserIdOrderByLoginTimeDesc(Long userId);
    List<UserSession> findByEmailOrderByLoginTimeDesc(String email);
    Optional<UserSession> findBySessionToken(String sessionToken);
    List<UserSession> findByIsActiveTrue();
    List<UserSession> findByLoginTimeBetween(LocalDateTime start, LocalDateTime end);
    long countByIsActiveTrue();
}
