package com.example.stockMarketEmailScheduler.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendEmail(String content) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("no-reply-stockbot@gmail.com");
        message.setTo("tarunh195@gmail.com");
        message.setSubject("Daily Stock Recommendation (3-5 Day Profit Strategy)");
        message.setText(content);

        mailSender.send(message);
    }
}