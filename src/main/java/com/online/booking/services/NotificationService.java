package com.online.booking.services;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

@Service

public class NotificationService{
    @Autowired
    
    private final JavaMailSender mailSender;
    public NotificationService(JavaMailSender mailSender){
        this.mailSender = mailSender;
    }
    
    public void sendTicketEmail(String to, String subject, String body){
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);
        mailSender.send(message);
    }
}
