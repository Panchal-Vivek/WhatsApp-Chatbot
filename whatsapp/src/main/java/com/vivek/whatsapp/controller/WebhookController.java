package com.vivek.whatsapp.controller;

import com.vivek.whatsapp.dto.MessageRequest;
import com.vivek.whatsapp.dto.MessageResponse;
import com.vivek.whatsapp.service.BotService;
import com.vivek.whatsapp.validation.MessageValidator;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/webhook")
public class WebhookController {

    private final BotService botService;
    private final MessageValidator validator;

    public WebhookController(BotService botService, MessageValidator validator) {
        this.botService = botService;
        this.validator = validator;
    }

    @PostMapping
    public ResponseEntity<MessageResponse> receiveMessage(
            @RequestBody MessageRequest request) {

        validator.validate(request);

        String reply = botService.generateReply(request.getMessage());

        MessageResponse response = new MessageResponse(reply, "BOT");

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Webhook service is running");
    }
}