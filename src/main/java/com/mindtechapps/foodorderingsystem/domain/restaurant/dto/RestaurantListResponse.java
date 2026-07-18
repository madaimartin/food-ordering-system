package com.mindtechapps.foodorderingsystem.domain.restaurant.dto;

import lombok.Builder;

@Builder
public record RestaurantListResponse(
    Long id,
    String name,
    String description
) {}
