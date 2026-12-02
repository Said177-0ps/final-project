package com.example.demo.controller;

import com.example.demo.filter.ProductFilter;
import com.example.demo.model.dto.category.CategoryDTO;
import com.example.demo.model.dto.category.CategoryUpdateRequest;
import com.example.demo.model.dto.product.ProductCreateRequest;
import com.example.demo.model.dto.product.ProductDTO;
import com.example.demo.model.dto.product.ProductUpdateRequest;
import com.example.demo.service.interfaces.ProductService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.nio.file.AccessDeniedException;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/create")
    @PreAuthorize("hasAnyRole('SELLER','ADMIN')")
    public ProductDTO createProduct(@RequestBody @Valid ProductCreateRequest request) {
        return productService.createProduct(request);
    }


    @GetMapping("/all")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN', 'SELLER')")
    public Page<ProductDTO> getAll(
            @RequestParam (defaultValue = "0") int page,
            @RequestParam (defaultValue = "5") int size,
            @RequestParam (defaultValue = "price") String sortBy,
            @RequestParam (defaultValue = "asc") String direction
    ) {
        return productService.getAll(page, size, sortBy, direction);
    }

    @GetMapping("/filter")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN', 'SELLER')")
    public Page<ProductDTO> filterProducts(
            @RequestParam (defaultValue = "0") int page,
            @RequestParam (defaultValue = "5") int size,
            @RequestParam (defaultValue = "price") String sortBy,
            @RequestParam (defaultValue = "asc") String direction,
            @RequestParam (required = false) String brand,
            @RequestParam (required = false) String model,
            @RequestParam (required = false) Double minPrice,
            @RequestParam (required = false) Double maxPrice,
            @RequestParam (required = false) Double minRating,
            @RequestParam (required = false) Double maxRating

    ) {
        ProductFilter filter = new ProductFilter();
        filter.setBrand(brand);
        filter.setModel(model);
        filter.setMaxPrice(maxPrice);
        filter.setMinPrice(minPrice);
        filter.setMinRating(minRating);
        filter.setMaxRating(maxRating);
        return productService.filterProducts(page, size, sortBy, direction, filter);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN', 'SELLER')")
    public ProductDTO getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SELLER')")
    public ProductDTO updateProduct(@PathVariable Long id, @RequestBody @Valid ProductUpdateRequest request) throws AccessDeniedException {
        return productService.updateProduct(id, request);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SELLER')")
    public void deleteProduct(@PathVariable Long id) throws AccessDeniedException{
        productService.deleteProduct(id);
    }
}
