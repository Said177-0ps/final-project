package com.example.demo.model.dto;

import com.example.demo.model.entity.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponse {
    private Long id;
    private String name;
    private String surname;
    private String email;
    private String phone;
    private String country;
    private String city;
    private String address;
    private String zipCode;
    private Long totalPrice;
    private Status status;
    private LocalDateTime createdAt;
    private Long userId;
}
