package com.garden.planner.service;

import org.springframework.stereotype.Service;

@Service
public class EmailService {
    
    /**
     * In a production environment, you would use JavaMailSender to send real emails.
     * For this demo, we'll just log the email content.
     */
    public void sendPasswordResetEmail(String toEmail, String resetLink) {
        // In production, configure JavaMailSender and send actual email
        // For now, we'll simulate by logging
        
        String subject = "Password Reset Request - Smart Garden Planner";
        String message = String.format(
            "Hello,\n\n" +
            "You requested to reset your password for Smart Garden Planner.\n\n" +
            "Click the link below to reset your password:\n%s\n\n" +
            "This link will expire in 1 hour.\n\n" +
            "If you didn't request this, please ignore this email.\n\n" +
            "Best regards,\n" +
            "Smart Garden Planner Team",
            resetLink
        );
        
        System.out.println("=================================");
        System.out.println("EMAIL SENT TO: " + toEmail);
        System.out.println("SUBJECT: " + subject);
        System.out.println("MESSAGE:\n" + message);
        System.out.println("=================================");
        
        // TODO: In production, uncomment and configure:
        // MimeMessage mimeMessage = mailSender.createMimeMessage();
        // MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, "utf-8");
        // helper.setTo(toEmail);
        // helper.setSubject(subject);
        // helper.setText(message, true);
        // mailSender.send(mimeMessage);
    }
}
