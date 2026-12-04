package com.example.demo.model.dto.order;

import com.example.demo.model.entity.Order;
import com.example.demo.model.entity.Product;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItemResponse {
    private Long id;
    private Long productId;
    private String brand;
    private String model;
    private Long quantity;
    private Long price;
    private Long totalPrice;
}
