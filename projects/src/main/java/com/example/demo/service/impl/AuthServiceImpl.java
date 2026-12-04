package com.example.demo.service.impl;

import com.example.demo.exception.BadRequestException;
import com.example.demo.exception.EmailAlreadyExists;
import com.example.demo.exception.UsernameAlreadyExists;
import com.example.demo.model.dto.auth.LoginRequest;
import com.example.demo.model.dto.auth.LoginResponse;
import com.example.demo.model.dto.auth.RegisterRequest;
import com.example.demo.model.entity.User;
import com.example.demo.model.entity.enums.Role;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.interfaces.AuthService;
import com.example.demo.service.jwt.JwtService;
import com.example.demo.service.otp.OtpService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final OtpService otpService;



    @Override
    public String register(RegisterRequest registerRequest) {
        if (userRepository.findByUsername(registerRequest.getUsername()).isPresent()) {
            throw new UsernameAlreadyExists("Username already exists");
        }

        if (userRepository.findByEmail(registerRequest.getEmail()).isPresent()) {
            throw new EmailAlreadyExists("Email Already exists");
        }

        Role role = registerRequest.getRole() == null
                ? Role.USER
                :registerRequest.getRole();

        if (role == Role.ADMIN) {
            throw new BadRequestException("Cannot Register as admin");
        }

        User user = User.builder()
                .username(registerRequest.getUsername())
                .email(registerRequest.getEmail())
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .role(role)
                .enabled(false)
                .build();

        userRepository.save(user);

//        User user = new User();
//        user.setUsername(registerRequest.getUsername());
//        user.setEmail(registerRequest.getEmail());
//        user.setEnabled(false);
//        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
//        user.setRole(Role.USER);
//        userRepository.save(user);

        otpService.generateAndSendOtp(user.getEmail());


        return "Successfully Register Done! Now you can Verify Your email.";
    }

    @Override
    public String verifyOtp(String email, String code) {
        otpService.verifyOtp(email, code);

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User Not Found"));

        user.setEnabled(true);
        userRepository.save(user);

        return "Account Verified!";
    }

    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        User user = userRepository.findByUsername(loginRequest.getUsername())
                .orElseThrow(() -> new RuntimeException("User not registered"));

        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
          throw new RuntimeException("Invalid Password");
        }

        if (!user. isEnabled()) {
            throw new RuntimeException("Account not verified");
        }
        String token = jwtService.generateToken(user.getUsername(), user.getRole().name());

        return LoginResponse.builder()
                .accessToken(token)
                .tokenType("Bearer")
                .build();
    }
}
