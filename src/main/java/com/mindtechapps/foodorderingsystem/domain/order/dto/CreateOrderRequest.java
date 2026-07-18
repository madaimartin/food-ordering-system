package com.mindtechapps.foodorderingsystem.domain.order.dto;

import com.mindtechapps.foodorderingsystem.domain.orderitem.dto.CreateOrderItemRequest;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record CreateOrderRequest(
    @NotNull(message = "customerId is required")
    Long customerId,

    @NotNull(message = "restaurantId is required")
    Long restaurantId,

    @NotEmpty(message = "items must not be empty")
    List<CreateOrderItemRequest> items
) {}
