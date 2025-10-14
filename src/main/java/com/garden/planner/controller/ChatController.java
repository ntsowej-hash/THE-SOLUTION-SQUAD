package com.garden.planner.controller;

import com.garden.planner.model.ChatMessage;
import com.garden.planner.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class ChatController {

    @Autowired
    private ChatService chatService;

    @MessageMapping("/chat.sendMessage")
    @SendTo("/topic/public")
    public ChatMessage sendMessage(@Payload ChatMessage chatMessage) {
        // Save message to database and return with timestamp
        return chatService.saveMessage(chatMessage);
    }

    @MessageMapping("/chat.addUser")
    @SendTo("/topic/public")
    public ChatMessage addUser(@Payload ChatMessage chatMessage, 
                               SimpMessageHeaderAccessor headerAccessor) {
        // Add username in web socket session
        headerAccessor.getSessionAttributes().put("username", chatMessage.getSender());
        
        // Save join message to database
        return chatService.saveMessage(chatMessage);
    }
    
    @GetMapping("/chat")
    public String chat() {
        return "chat";
    }
    
    @GetMapping("/api/chat/history")
    public ResponseEntity<List<ChatMessage>> getChatHistory() {
        List<ChatMessage> messages = chatService.getAllMessages();
        return ResponseEntity.ok(messages);
    }
}
