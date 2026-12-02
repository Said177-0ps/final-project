package com.example.demo.filter;

import com.example.demo.model.entity.Product;
import org.springframework.data.jpa.domain.Specification;

public class ProductSpecification {

    public static Specification<Product> filterProducts(ProductFilter filter) {
        return ((root, query, criteriaBuilder) -> {
            var predicate = criteriaBuilder.conjunction();
           if (filter.getBrand() != null) {
              predicate = criteriaBuilder.and(predicate,
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("brand")),
                            "%" + filter.getBrand().toLowerCase() + "%"));
           }

            if (filter.getModel() != null) {
                predicate = criteriaBuilder.and(predicate,
                        criteriaBuilder.like(criteriaBuilder.lower(root.get("model")),
                                "%" + filter.getModel().toLowerCase() + "%"));
            }

            if (filter.getMaxPrice() != null) {
                predicate = criteriaBuilder.and(predicate,
                        criteriaBuilder.lessThanOrEqualTo(root.get("price"),filter.getMaxPrice()));
            }

            if (filter.getMinPrice() != null) {
                predicate = criteriaBuilder.and(predicate,
                        criteriaBuilder.greaterThanOrEqualTo(root.get("price"),filter.getMinPrice()));
            }

            if (filter.getMinRating() != null) {
                predicate = criteriaBuilder.and(predicate,
                        criteriaBuilder.greaterThanOrEqualTo(root.get("rating"),filter.getMinRating()));
            }

            if (filter.getMaxRating() != null) {
                predicate = criteriaBuilder.and(predicate,
                        criteriaBuilder.lessThanOrEqualTo(root.get("rating"),filter.getMaxRating()));
            }

           return predicate;
      });
    }
}
