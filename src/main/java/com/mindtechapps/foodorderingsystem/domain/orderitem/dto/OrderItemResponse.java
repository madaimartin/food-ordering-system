package com.mindtechapps.foodorderingsystem.domain.orderitem.dto;

import lombok.Builder;

@Builder
public record OrderItemResponse(
    Long id,
    Long itemId,
    String itemName,
    Integer quantity,
    String specialInstructions
) {}
