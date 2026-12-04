package com.example.demo.controller;

import com.example.demo.model.dto.order.OrderCreateRequest;
import com.example.demo.model.dto.order.OrderResponse;
import com.example.demo.model.entity.enums.Status;
import com.example.demo.service.interfaces.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping("/create")
    @PreAuthorize("hasAnyRole('USER', 'SELLER', 'ADMIN')")
    public OrderResponse createOrder(@Valid @RequestBody OrderCreateRequest request) {

        return orderService.createOrder(request);
    }

    @GetMapping("/my")
    @PreAuthorize("hasAnyRole('USER', 'SELLER', 'ADMIN')")
    public List<OrderResponse> getMyOrders() {
        return orderService.getMyOrders();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'SELLER', 'ADMIN')")
    public OrderResponse getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    public List<OrderResponse> getAllOrders() {
        return orderService.getAllOrders();
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public OrderResponse updateOrderStatus(@PathVariable Long id,
            @RequestParam Status status) {

        return orderService.updateOrderStatus(id, status);
    }

}
