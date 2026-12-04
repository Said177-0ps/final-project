package com.example.demo.service.interfaces;

import com.example.demo.model.dto.order.OrderCreateRequest;
import com.example.demo.model.dto.order.OrderResponse;
import com.example.demo.model.entity.enums.Status;

import org.springframework.security.access.AccessDeniedException;
import java.util.List;

public interface OrderService {
    OrderResponse createOrder(OrderCreateRequest request);

    List<OrderResponse> getMyOrders();

    OrderResponse getOrderById(Long id);

    List<OrderResponse> getAllOrders();

    OrderResponse updateOrderStatus(Long id, Status status);
}
