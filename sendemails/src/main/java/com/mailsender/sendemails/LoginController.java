package com.mailsender.sendemails;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {

    @Autowired
    private JavaMailSender mailSender;

    @PostMapping("/")
    public String sendEmail() {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setFrom("foodwagon.vercel@gmail.com");
        message.setTo("jayakrishna3104@gmail.com");
        message.setSubject("Welcome Mail"); // missing in your code
        message.setText("Hi Welcome to our website");

        mailSender.send(message); // 🔥 THIS LINE IS IMPORTANT

        return "Email Sent Successfully!";
    }
}