package com.example.demo.model.dto.product;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {
    private Long id;
    private String brand;
    private String model;
    private String description;
    private Long amount;
    private Long price;
    private String imageUrl;
    private Double rating;

    private Long categoryId;

    private Long sellerId;
    private String sellerUsername;
}
