package com.example.demo.service.interfaces;

import com.example.demo.model.dto.auth.LoginRequest;
import com.example.demo.model.dto.auth.RegisterRequest;

public interface AuthService {
    String register(RegisterRequest registerRequest);
    String verifyOtp(String email, String code);
    String login(LoginRequest loginRequest);
}
