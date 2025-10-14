package com.garden.planner.service;

import com.garden.planner.model.PasswordResetToken;
import com.garden.planner.model.User;
import com.garden.planner.repository.PasswordResetTokenRepository;
import com.garden.planner.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PasswordResetService {
    
    @Autowired
    private PasswordResetTokenRepository tokenRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private EmailService emailService;
    
    @Transactional
    public String createPasswordResetToken(String email) {
        // Check if user exists
        Optional<User> userOptional = userRepository.findByEmail(email);
        if (!userOptional.isPresent()) {
            throw new IllegalArgumentException("No user found with email: " + email);
        }
        
        // Delete any existing tokens for this email
        tokenRepository.deleteByEmail(email);
        
        // Generate new token
        String token = UUID.randomUUID().toString();
        
        // Create and save token
        PasswordResetToken resetToken = new PasswordResetToken();
        resetToken.setToken(token);
        resetToken.setEmail(email);
        
        tokenRepository.save(resetToken);
        
        // Send email with reset link
        String resetLink = "http://localhost:8080/reset-password?token=" + token;
        emailService.sendPasswordResetEmail(email, resetLink);
        
        return token;
    }
    
    public boolean validateToken(String token) {
        Optional<PasswordResetToken> resetToken = tokenRepository.findByToken(token);
        
        if (!resetToken.isPresent()) {
            return false;
        }
        
        PasswordResetToken tokenEntity = resetToken.get();
        
        // Check if token is expired or already used
        if (tokenEntity.isExpired() || tokenEntity.isUsed()) {
            return false;
        }
        
        return true;
    }
    
    @Transactional
    public boolean resetPassword(String token, String newPassword) {
        Optional<PasswordResetToken> resetToken = tokenRepository.findByToken(token);
        
        if (!resetToken.isPresent()) {
            return false;
        }
        
        PasswordResetToken tokenEntity = resetToken.get();
        
        // Validate token
        if (tokenEntity.isExpired() || tokenEntity.isUsed()) {
            return false;
        }
        
        // Get user and update password
        Optional<User> userOptional = userRepository.findByEmail(tokenEntity.getEmail());
        if (!userOptional.isPresent()) {
            return false;
        }
        
        User user = userOptional.get();
        user.setPassword(newPassword); // In production, hash this password!
        userRepository.save(user);
        
        // Mark token as used
        tokenEntity.setUsed(true);
        tokenRepository.save(tokenEntity);
        
        return true;
    }
    
    @Transactional
    public void cleanupExpiredTokens() {
        List<PasswordResetToken> expiredTokens = tokenRepository.findByExpiryDateBefore(LocalDateTime.now());
        tokenRepository.deleteAll(expiredTokens);
    }
}
