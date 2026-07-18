package com.mindtechapps.foodorderingsystem.domain.restaurant.dto;

import com.mindtechapps.foodorderingsystem.domain.menuitem.dto.MenuItemResponse;
import lombok.Builder;

import java.util.List;

@Builder
public record RestaurantDetailsResponse(
    Long id,
    String name,
    String description,
    String address,
    String phone,
    List<MenuItemResponse> menu
) {}
