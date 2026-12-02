package com.example.demo.model.dto.auth;

import com.example.demo.model.entity.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {

    @NotBlank(message = "Username is required")
    private String username;
    @Email
    private String email;
    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "password must include at leats 8 characters")
    private String password;

    private Role role;
}
