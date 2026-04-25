package com.vivek.whatsapp.dto;

import java.time.LocalDateTime;

public class MessageResponse {

    private String reply;
    private String sender;
    private LocalDateTime timestamp;

    public MessageResponse(String reply, String sender) {
        this.reply = reply;
        this.sender = sender;
        this.timestamp = LocalDateTime.now();
    }

    public String getReply() { return reply; }
    public String getSender() { return sender; }
    public LocalDateTime getTimestamp() { return timestamp; }
}