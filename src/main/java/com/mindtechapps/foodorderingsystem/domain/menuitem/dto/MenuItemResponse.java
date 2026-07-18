package com.mindtechapps.foodorderingsystem.domain.menuitem.dto;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record MenuItemResponse(
        Long id,
        String name,
        String description,
        BigDecimal price,
        boolean available
) {}
