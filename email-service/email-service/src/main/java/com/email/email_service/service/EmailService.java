package com.email.email_service.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendEmail(String toEmail,
                          String product,
                          int quantity) {

        SimpleMailMessage message =
                new SimpleMailMessage();

        message.setTo(toEmail);
        message.setSubject("Order Confirmation");

        message.setText(
                "Your order has been created successfully.\n\n" +
                "Product: " + product + "\n" +
                "Quantity: " + quantity
        );

        mailSender.send(message);

        System.out.println("Email sent to: " + toEmail);
    }
}