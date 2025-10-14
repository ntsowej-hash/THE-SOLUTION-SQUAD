package com.garden.planner.service;

import com.garden.planner.model.User;
import com.garden.planner.model.UserSession;
import com.garden.planner.repository.UserRepository;
import com.garden.planner.repository.UserSessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private UserSessionRepository sessionRepository;
    
    public User registerUser(String fullName, String email, String password) {
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email already exists");
        }
        
        User user = new User();
        user.setFullName(fullName);
        user.setEmail(email);
        user.setPassword(password); // In production, hash the password!
        
        return userRepository.save(user);
    }
    
    public Optional<User> loginUser(String email, String password, String ipAddress, String userAgent) {
        Optional<User> user = userRepository.findByEmail(email);
        if (user.isPresent() && user.get().getPassword().equals(password)) {
            // Create session tracking
            createUserSession(user.get(), ipAddress, userAgent);
            return user;
        }
        return Optional.empty();
    }
    
    public String createUserSession(User user, String ipAddress, String userAgent) {
        UserSession session = new UserSession();
        session.setUserId(user.getId());
        session.setEmail(user.getEmail());
        session.setSessionToken(UUID.randomUUID().toString());
        session.setIpAddress(ipAddress);
        session.setUserAgent(userAgent);
        session.setActive(true);
        
        sessionRepository.save(session);
        return session.getSessionToken();
    }
    
    public void logoutUser(String sessionToken) {
        Optional<UserSession> session = sessionRepository.findBySessionToken(sessionToken);
        if (session.isPresent()) {
            UserSession userSession = session.get();
            userSession.setActive(false);
            userSession.setLogoutTime(LocalDateTime.now());
            sessionRepository.save(userSession);
        }
    }
    
    public List<UserSession> getUserSessions(Long userId) {
        return sessionRepository.findByUserIdOrderByLoginTimeDesc(userId);
    }
    
    public List<UserSession> getActiveSessions() {
        return sessionRepository.findByIsActiveTrue();
    }
    
    public long getActiveSessionCount() {
        return sessionRepository.countByIsActiveTrue();
    }
    
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    
    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }
}
