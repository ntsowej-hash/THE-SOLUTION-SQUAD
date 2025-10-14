package com.garden.planner.controller;

import com.garden.planner.model.User;
import com.garden.planner.model.UserSession;
import com.garden.planner.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(@RequestBody Map<String, String> request) {
        try {
            String fullName = request.get("fullName");
            String email = request.get("email");
            String password = request.get("password");
            
            User user = userService.registerUser(fullName, email, password);
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Registration successful");
            response.put("userId", user.getId().toString());
            response.put("email", user.getEmail());
            response.put("fullName", user.getFullName());
            
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> request, 
                                                      HttpServletRequest httpRequest) {
        String email = request.get("email");
        String password = request.get("password");
        
        // Get IP address and user agent
        String ipAddress = getClientIpAddress(httpRequest);
        String userAgent = httpRequest.getHeader("User-Agent");
        
        Optional<User> user = userService.loginUser(email, password, ipAddress, userAgent);
        
        Map<String, Object> response = new HashMap<>();
        if (user.isPresent()) {
            response.put("success", true);
            response.put("message", "Login successful");
            response.put("userId", user.get().getId().toString());
            response.put("email", user.get().getEmail());
            response.put("fullName", user.get().getFullName());
            return ResponseEntity.ok(response);
        } else {
            response.put("success", false);
            response.put("message", "Invalid email or password");
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @PostMapping("/logout")
    public ResponseEntity<Map<String, Object>> logout(@RequestBody Map<String, String> request) {
        String sessionToken = request.get("sessionToken");
        
        userService.logoutUser(sessionToken);
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Logged out successfully");
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }
    
    @GetMapping("/sessions/active")
    public ResponseEntity<Map<String, Object>> getActiveSessions() {
        List<UserSession> sessions = userService.getActiveSessions();
        long count = userService.getActiveSessionCount();
        
        Map<String, Object> response = new HashMap<>();
        response.put("activeSessions", sessions);
        response.put("count", count);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/sessions/user/{userId}")
    public ResponseEntity<List<UserSession>> getUserSessions(@PathVariable Long userId) {
        List<UserSession> sessions = userService.getUserSessions(userId);
        return ResponseEntity.ok(sessions);
    }
    
    private String getClientIpAddress(HttpServletRequest request) {
        String xForwardedForHeader = request.getHeader("X-Forwarded-For");
        if (xForwardedForHeader == null) {
            return request.getRemoteAddr();
        } else {
            return xForwardedForHeader.split(",")[0];
        }
    }
}
