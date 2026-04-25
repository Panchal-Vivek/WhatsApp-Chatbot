package com.vivek.whatsapp.validation;

import com.vivek.whatsapp.dto.MessageRequest;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
public class MessageValidator {

    public void validate(MessageRequest request) {

        if (request == null) {
            throw new IllegalArgumentException("Request cannot be null");
        }

        if (!StringUtils.hasText(request.getMessage())) {
            throw new IllegalArgumentException(ValidationConstants.MESSAGE_EMPTY);
        }

        if (!StringUtils.hasText(request.getSender())) {
            throw new IllegalArgumentException(ValidationConstants.SENDER_EMPTY);
        }
    }
}