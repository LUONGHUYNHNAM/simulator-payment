package com.simulator.order_service.service;

import com.simulator.order_service.dto.OrderRequest;
import com.simulator.order_service.entity.Order;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;


public interface OrderService {
    Order createOrder(OrderRequest orderRequest);
    void updateOrder(Long id, String status);
    Optional<Order> findByOrderId(Long id);

    default void validateOrder(OrderRequest request) {
        if (request.totalAmount() == null || request.totalAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Total amount must be greater than zero");
        }
    }

}
