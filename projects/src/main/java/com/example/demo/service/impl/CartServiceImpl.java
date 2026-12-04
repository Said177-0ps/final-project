package com.example.demo.service.impl;

import com.example.demo.exception.CartItemNotFoundException;
import com.example.demo.exception.InsufficientStockException;
import com.example.demo.exception.ProductNotFoundException;
import com.example.demo.model.dto.cart.AddToCartRequest;
import com.example.demo.model.dto.cart.CartItemResponse;
import com.example.demo.model.dto.cart.CartResponse;
import com.example.demo.model.dto.cart.UpdateCartItemRequest;
import com.example.demo.model.entity.Cart;
import com.example.demo.model.entity.CartItem;
import com.example.demo.model.entity.Product;
import com.example.demo.model.entity.User;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.cart.CartItemRepository;
import com.example.demo.repository.cart.CartRepository;
import com.example.demo.service.interfaces.CartService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CartServiceImpl implements CartService {
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    @Override
    public CartResponse getCart() {
        Cart cart = getOrCreateCart();
        return mapToCartResponse(cart);
    }


    @Override
    public CartResponse addItem(AddToCartRequest request) {

        Cart cart = getOrCreateCart();

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() ->
                        new ProductNotFoundException("Product not found"));

        Optional<CartItem> existingItem =
                cartItemRepository.findByCartAndProduct(cart, product);

        long newQuantity;

        if (existingItem.isPresent()) {
            newQuantity = existingItem.get().getQuantity() + request.getQuantity();
        } else {
            newQuantity = request.getQuantity();
        }

        checkStock(product, newQuantity);

        if (existingItem.isPresent()) {
            CartItem item = existingItem.get();
            item.setQuantity(newQuantity);
            cartItemRepository.save(item);
        } else {
            CartItem item = new CartItem();
            item.setCart(cart);
            item.setProduct(product);
            item.setQuantity(newQuantity);

            cartItemRepository.save(item);
        }

        return mapToCartResponse(cart);
    }

    @Override
    public CartResponse updateItem(Long id, UpdateCartItemRequest request) {

        Cart cart = getOrCreateCart();

        CartItem item = cartItemRepository.findById(id)
                .orElseThrow(() ->
                        new CartItemNotFoundException("Cart item not found"));

        if (!item.getCart().getId().equals(cart.getId())) {
            throw new CartItemNotFoundException("Cart item not found");
        }

        checkStock(item.getProduct(), request.getQuantity());

        item.setQuantity(request.getQuantity());

        cartItemRepository.save(item);

        return mapToCartResponse(cart);
    }


    @Override
    public void removeItem(Long id) {

        Cart cart = getOrCreateCart();

        CartItem item = cartItemRepository.findById(id)
                .orElseThrow(() ->
                        new CartItemNotFoundException("Cart item not found"));

        if (!item.getCart().getId().equals(cart.getId())) {
            throw new CartItemNotFoundException("Cart item not found");
        }

        cartItemRepository.delete(item);
    }


    @Override
    public void clearCart() {

        Cart cart = getOrCreateCart();

        cartItemRepository.deleteAllByCart(cart);
    }


    // Найти или создать корзину текущего пользователя
    private Cart getOrCreateCart() {

        String username = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found"));

        return cartRepository.findByUser(user)
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUser(user);
                    return cartRepository.save(newCart);
                });
    }


    private void checkStock(Product product, Long quantity) {

        if (product.getAmount() == null ||
                product.getAmount() < quantity) {

            throw new InsufficientStockException(
                    "Not enough stock for " + product.getBrand()
            );
        }
    }


    private CartResponse mapToCartResponse(Cart cart) {

        List<CartItem> cartItems = cartItemRepository.findByCart(cart);

        List<CartItemResponse> items = cartItems.stream()
                .map(item -> new CartItemResponse(
                        item.getId(),
                        item.getProduct().getId(),
                        item.getProduct().getBrand(),
                        item.getProduct().getModel(),
                        item.getQuantity(),
                        item.getProduct().getPrice(),
                        item.getProduct().getPrice() * item.getQuantity()
                ))
                .toList();

        Long totalPrice = items.stream()
                .mapToLong(CartItemResponse::getTotalPrice)
                .sum();

        return new CartResponse(
                cart.getId(),
                cart.getUser().getId(),
                items,
                totalPrice
        );
    }
}

