package com.example.demo.controller;

import com.example.demo.model.dto.cart.AddToCartRequest;
import com.example.demo.model.dto.cart.CartResponse;
import com.example.demo.model.dto.cart.UpdateCartItemRequest;
import com.example.demo.service.interfaces.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;

    // 1. Получить корзину
    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'SELLER', 'ADMIN')")
    public CartResponse getCart() {
        return cartService.getCart();
    }

    // 2. Добавить товар
    @PostMapping("/items")
    @PreAuthorize("hasAnyRole('USER', 'SELLER', 'ADMIN')")
    public CartResponse addItem(
            @RequestBody @Valid AddToCartRequest request) {

        return cartService.addItem(request);
    }

    // 3. Изменить количество товара
    @PutMapping("/items/{id}")
    @PreAuthorize("hasAnyRole('USER', 'SELLER', 'ADMIN')")
    public CartResponse updateItem(
            @PathVariable Long id,
            @RequestBody @Valid UpdateCartItemRequest request) {

        return cartService.updateItem(id, request);
    }

    // 4. Удалить товар
    @DeleteMapping("/items/{id}")
    @PreAuthorize("hasAnyRole('USER', 'SELLER', 'ADMIN')")
    public ResponseEntity<Void> removeItem(
            @PathVariable Long id) {

        cartService.removeItem(id);

        return ResponseEntity.noContent().build();
    }

    // 5. Очистить корзину
    @DeleteMapping
    @PreAuthorize("hasAnyRole('USER', 'SELLER', 'ADMIN')")
    public ResponseEntity<Void> clearCart() {

        cartService.clearCart();

        return ResponseEntity.noContent().build();
    }
}

