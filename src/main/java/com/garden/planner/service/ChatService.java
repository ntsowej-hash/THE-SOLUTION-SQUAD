package com.garden.planner.service;

import com.garden.planner.model.ChatMessage;
import com.garden.planner.model.ChatMessageEntity;
import com.garden.planner.repository.ChatMessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ChatService {
    
    @Autowired
    private ChatMessageRepository chatMessageRepository;
    
    private final DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
    
    public ChatMessage saveMessage(ChatMessage chatMessage) {
        // Save to database
        ChatMessageEntity entity = new ChatMessageEntity();
        entity.setContent(chatMessage.getContent());
        entity.setSender(chatMessage.getSender());
        entity.setMessageType(chatMessage.getType().toString());
        
        ChatMessageEntity saved = chatMessageRepository.save(entity);
        
        // Add timestamp to response
        chatMessage.setTimestamp(saved.getCreatedAt().format(timeFormatter));
        
        return chatMessage;
    }
    
    public List<ChatMessage> getRecentMessages(int limit) {
        List<ChatMessageEntity> entities = chatMessageRepository.findTop100ByOrderByCreatedAtDesc();
        
        // Reverse to get chronological order and limit
        return entities.stream()
                .limit(limit)
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<ChatMessage> getAllMessages() {
        List<ChatMessageEntity> entities = chatMessageRepository.findAllByOrderByCreatedAtAsc();
        return entities.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public void deleteOldMessages(int daysToKeep) {
        LocalDateTime cutoffDate = LocalDateTime.now().minusDays(daysToKeep);
        List<ChatMessageEntity> oldMessages = chatMessageRepository.findAll().stream()
                .filter(msg -> msg.getCreatedAt().isBefore(cutoffDate))
                .collect(Collectors.toList());
        chatMessageRepository.deleteAll(oldMessages);
    }
    
    private ChatMessage convertToDTO(ChatMessageEntity entity) {
        ChatMessage dto = new ChatMessage();
        dto.setContent(entity.getContent());
        dto.setSender(entity.getSender());
        dto.setType(ChatMessage.MessageType.valueOf(entity.getMessageType()));
        dto.setTimestamp(entity.getCreatedAt().format(timeFormatter));
        return dto;
    }
}
