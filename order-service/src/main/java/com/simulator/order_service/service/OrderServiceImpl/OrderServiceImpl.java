package com.simulator.order_service.service.OrderServiceImpl;

import com.simulator.order_service.dto.OrderRequest;
import com.simulator.order_service.entity.Order;
import com.simulator.order_service.entity.OrderItem;
import com.simulator.order_service.repository.OrderRepository;
import com.simulator.order_service.service.OrderService;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.aspectj.weaver.ast.Or;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Order createOrder(OrderRequest orderRequest) {
        Order order = Order.builder()
                .userId(orderRequest.userId())
                .totalAmount(orderRequest.totalAmount())
                .status("PENDING")
                .build();
        List<OrderItem> items = orderRequest.items().stream()
                .map(i -> OrderItem.builder()
                        .itemId(i.productId())
                        .price(i.price())
                        .quantity(i.quantity())
                        .order(order)
                        .build()
                ).toList();
        order.setOrderItems(items);
        return orderRepository.save(order);
    }

    @Override
    public void updateOrder(Long id, String status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found with id : " + id));
        order.setStatus(status);
        order.setUpdatedAt(Instant.now());
        orderRepository.save(order);
    }

    @Override
    public Optional<Order> findByOrderId(Long id) {
        return orderRepository.findById(id);
    }
}
