package com.example.demo.model.dto.order;

import com.example.demo.model.entity.enums.Status;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponse {
    private Long id;
    private String name;
    private String surname;
    private String email;
    private Long phone;
    private String country;
    private String city;
    private String address;
    private String zipCode;
    private Long totalPrice;


    private Status status;
    private LocalDateTime createdAt;
    private Long userId;
    private List<OrderItemResponse> items;
}
