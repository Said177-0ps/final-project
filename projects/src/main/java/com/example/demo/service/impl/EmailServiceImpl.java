package com.example.demo.service.impl;

import com.example.demo.repository.OtpRepository;
import com.example.demo.service.interfaces.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {
    private final JavaMailSender mailSender;

    @Override
    public void sendOtp(String to, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Your Verification code");
        message.setText("Your 6-digit Otp cdoe is:" + otp + "\nIt expires in 5 minutes.");

        mailSender.send(message);
    }
}
