package com.mindtechapps.foodorderingsystem.domain.order.dto;

import com.mindtechapps.foodorderingsystem.domain.order.enums.OrderStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateOrderStatusRequest(
        @NotNull(message = "Status is required")
        OrderStatus status
) { }
