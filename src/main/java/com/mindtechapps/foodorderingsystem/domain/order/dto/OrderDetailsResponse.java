package com.mindtechapps.foodorderingsystem.domain.order.dto;

import com.mindtechapps.foodorderingsystem.domain.orderitem.dto.OrderItemResponse;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

@Builder
public record OrderDetailsResponse(
    Long id,
    String status,
    LocalDateTime createdAt,
    CustomerResponse customer,
    List<OrderItemResponse> items
) {}
