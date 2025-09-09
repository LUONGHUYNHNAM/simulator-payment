package com.simulator.order_service.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

public record OrderRequest(
        @NotNull(message = "User ID is required")
        Long userId,

        @NotNull(message = "Total amount is required")
        BigDecimal totalAmount,

        @Size(min = 1, message = "At least one item is required")
        List<OrderItemRequest> items
) {}