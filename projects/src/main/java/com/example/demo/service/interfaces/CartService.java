package com.example.demo.service.interfaces;

import com.example.demo.model.dto.cart.AddToCartRequest;
import com.example.demo.model.dto.cart.CartResponse;
import com.example.demo.model.dto.cart.UpdateCartItemRequest;

public interface CartService {
    CartResponse getCart();

    CartResponse addItem(AddToCartRequest request);

    CartResponse updateItem(Long id, UpdateCartItemRequest request);

    void removeItem(Long id);

    void clearCart();
}
