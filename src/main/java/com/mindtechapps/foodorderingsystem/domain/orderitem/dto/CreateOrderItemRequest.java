package com.mindtechapps.foodorderingsystem.domain.orderitem.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record CreateOrderItemRequest(
    @NotNull(message = "Item ID is required")
    Long itemId,

    @Min(value = 1, message = "Minimum allowed quantity is 1")
    Integer quantity,

    String specialInstructions
) {}
