package com.garden.planner.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChatMessage {
    private String content;
    private String sender;
    private MessageType type;
    private String timestamp;
    
    public enum MessageType {
        CHAT,
        JOIN,
        LEAVE
    }
}
