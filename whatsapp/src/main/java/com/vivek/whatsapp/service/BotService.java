package com.vivek.whatsapp.service;

import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class BotService {

    private static final Map<String, String> predefinedReplies = Map.of(
            "hi", "Hello ",
            "hello", "Hi there ",
            "bye", "Goodbye ",
            "help", "Available commands: hi, bye, help",
            "how are you", "I am fine"
    );

    public String generateReply(String message) {

        if (message == null || message.trim().isEmpty()) {
            return "Invalid message.";
        }

        String normalized = message.trim().toLowerCase();

        return predefinedReplies.getOrDefault(
                normalized,
                "I didn’t understand that. Try 'help'."
        );
    }
}