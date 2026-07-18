package com.mindtechapps.foodorderingsystem.domain.restaurant.dto;

import com.mindtechapps.foodorderingsystem.domain.order.enums.OrderStatus;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record RestaurantOrderResponse(
    Long id,
    String customerName,
    OrderStatus status,
    LocalDateTime createdAt
) {}
