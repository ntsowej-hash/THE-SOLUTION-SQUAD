package com.garden.planner.controller;

import com.garden.planner.service.PasswordResetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller
public class PasswordResetController {
    
    @Autowired
    private PasswordResetService passwordResetService;
    
    // Show forgot password page
    @GetMapping("/forgot-password")
    public String showForgotPasswordPage() {
        return "forgot-password";
    }
    
    // Show reset password page
    @GetMapping("/reset-password")
    public String showResetPasswordPage(@RequestParam("token") String token, Model model) {
        boolean isValid = passwordResetService.validateToken(token);
        
        if (!isValid) {
            model.addAttribute("error", "Invalid or expired reset link");
            return "reset-password-error";
        }
        
        model.addAttribute("token", token);
        return "reset-password";
    }
    
    // API endpoint to request password reset
    @PostMapping("/api/auth/forgot-password")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> requestPasswordReset(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        Map<String, Object> response = new HashMap<>();
        
        try {
            passwordResetService.createPasswordResetToken(email);
            response.put("success", true);
            response.put("message", "Password reset link has been sent to your email");
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "An error occurred. Please try again.");
            return ResponseEntity.internalServerError().body(response);
        }
    }
    
    // API endpoint to reset password
    @PostMapping("/api/auth/reset-password")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> resetPassword(@RequestBody Map<String, String> request) {
        String token = request.get("token");
        String newPassword = request.get("newPassword");
        
        Map<String, Object> response = new HashMap<>();
        
        boolean success = passwordResetService.resetPassword(token, newPassword);
        
        if (success) {
            response.put("success", true);
            response.put("message", "Password has been reset successfully");
            return ResponseEntity.ok(response);
        } else {
            response.put("success", false);
            response.put("message", "Invalid or expired reset link");
            return ResponseEntity.badRequest().body(response);
        }
    }
}
