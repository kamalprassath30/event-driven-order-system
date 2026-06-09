package com.email.email_service.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.email.email_service.service.EmailService;

@Service
public class EmailConsumer {

    private final EmailService emailService;

    public EmailConsumer(EmailService emailService) {
        this.emailService = emailService;
    }

    @KafkaListener(topics = "orders", groupId = "email-group")
    public void consume(String message) {

        String email =
                message.substring(message.indexOf("email:") + 7).trim();

        String product =
                message.substring(
                        message.indexOf("Order created:") + 15,
                        message.indexOf(", qty:")
                ).trim();

        String qty =
                message.substring(
                        message.indexOf("qty:") + 4,
                        message.indexOf(", email:")
                ).trim();

        emailService.sendEmail(
                email,
                product,
                Integer.parseInt(qty)
        );
    }
}