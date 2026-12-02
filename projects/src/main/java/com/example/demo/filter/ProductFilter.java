package com.example.demo.filter;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductFilter {
    private String brand;

    private String model;

    private Double minPrice;

    private Double maxPrice;

    private Double minRating;

    private Double maxRating;
}
