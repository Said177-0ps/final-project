package com.example.demo.service.impl;

import com.example.demo.exception.ProductNotFoundException;
import com.example.demo.filter.ProductFilter;
import com.example.demo.filter.ProductSpecification;
import com.example.demo.model.dto.product.ProductCreateRequest;
import com.example.demo.model.dto.product.ProductDTO;
import com.example.demo.model.dto.product.ProductUpdateRequest;
import com.example.demo.model.entity.Category;
import com.example.demo.model.entity.Product;
import com.example.demo.model.entity.User;
import com.example.demo.model.entity.enums.Role;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.interfaces.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.nio.file.AccessDeniedException;
import java.util.List;


@Service
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public ProductServiceImpl(ProductRepository productRepository, UserRepository userRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
    }


    @Override
    public ProductDTO createProduct(ProductCreateRequest request) {
        User currentUser = getCurrentUser();
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Product product = new Product();
        product.setBrand(request.getBrand());
        product.setModel(request.getModel());
        product.setDescription(request.getDescription());
        product.setRating(request.getRating());
        product.setAmount(request.getAmount());
        product.setPrice(request.getPrice());
        product.setImageUrl(request.getImageUrl());
        product.setSeller(currentUser);
        product.setCategory(category);

        Product saved = productRepository.save(product);

        return mapToProductDto(saved);
    }


    @Override
    public Page<ProductDTO> getAll(int page, int size, String sortBy,String direction) {
        Sort sort = direction.equalsIgnoreCase("asc") ?
                Sort.by(sortBy).ascending() :
                Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Product> product = productRepository.findAll(pageable);

        return product.map(this::mapToProductDto);
    }

    @Override
    public Page<ProductDTO> filterProducts(int page, int size, String direction, String sortBy, ProductFilter filter) {
        Sort sort = direction.equalsIgnoreCase("asc") ?
                Sort.by(sortBy).ascending() :
                Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Product> product = productRepository.findAll(ProductSpecification.filterProducts(filter), pageable);

        return product.map(this::mapToProductDto);
    }


    @Override
    public ProductDTO getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("product doesnt exists"));
        return mapToProductDto(product);
    }

    @Override
    public ProductDTO updateProduct(Long id, ProductUpdateRequest request) throws AccessDeniedException {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Not Found"));

        checkOwnerOrAdmin(product);

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        product.setBrand(request.getBrand());
        product.setModel(request.getModel());
        product.setRating(request.getRating());
        product.setDescription(request.getDescription());
        product.setAmount(request.getAmount());
        product.setPrice(request.getPrice());
        product.setCategory(category);
        product.setImageUrl(request.getImageUrl());

        Product updated = productRepository.save(product);

        return mapToProductDto(updated);
    }

    @Override
    public List<ProductDTO> getSellerProducts() {
        User currentUser = getCurrentUser();

        return productRepository.findBySeller(currentUser)
                .stream()
                .map(this::mapToProductDto)
                .toList();
    }

    @Override
    public void deleteProduct(Long id) throws AccessDeniedException {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Book Not found"));

        checkOwnerOrAdmin(product);
        productRepository.delete(product);
    }

    private void checkOwnerOrAdmin(Product product) throws AccessDeniedException {
        User currentUser = getCurrentUser();
        boolean isAdmin = currentUser.getRole() == Role.ADMIN;
        boolean isOwner = product.getSeller() != null && product.getSeller().getId().equals(currentUser.getId());

        if (!isAdmin && !isOwner) {
            throw new AccessDeniedException("You can manage your own products!");
        }
    }

    private User getCurrentUser() {
        String login = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();
        return userRepository.findByEmail(login)
                .or(() -> userRepository.findByUsername(login))
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    private ProductDTO mapToProductDto(Product product) {
        ProductDTO dto = new ProductDTO();
        dto.setId(product.getId());
        dto.setBrand(product.getBrand());
        dto.setModel(product.getModel());
        dto.setDescription(product.getDescription());
        dto.setAmount(product.getAmount());
        dto.setPrice(product.getPrice());
        dto.setImageUrl(product.getImageUrl());
        dto.setRating(product.getRating());

        if (product.getCategory() != null) {
            dto.setCategoryId(product.getCategory().getId());
        }

        if (product.getSeller() != null) {
            dto.setSellerId(product.getSeller().getId());
            dto.setSellerUsername(product.getSeller().getUsername());
        }
        return dto;
    }
}
