package com.example.demo.service.interfaces;

import com.example.demo.filter.ProductFilter;
import com.example.demo.model.dto.product.ProductCreateRequest;
import com.example.demo.model.dto.product.ProductDTO;
import com.example.demo.model.dto.product.ProductUpdateRequest;
import org.springframework.data.domain.Page;

import java.nio.file.AccessDeniedException;
import java.util.List;

public interface ProductService {
    ProductDTO createProduct(ProductCreateRequest request);

    Page<ProductDTO> getAll(int page, int size, String direction, String sortBy);

    Page<ProductDTO> filterProducts(int page, int size, String sortBy,String direction, ProductFilter filter);

    ProductDTO getProductById(Long id);

    ProductDTO updateProduct(Long id, ProductUpdateRequest request) throws AccessDeniedException;

    List<ProductDTO> getSellerProducts();

    void deleteProduct(Long id) throws AccessDeniedException;
}
