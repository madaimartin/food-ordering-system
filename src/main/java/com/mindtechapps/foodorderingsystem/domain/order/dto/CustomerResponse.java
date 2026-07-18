package com.mindtechapps.foodorderingsystem.domain.order.dto;

import lombok.Builder;

@Builder
public record CustomerResponse(
    Long id,
    String username,
    String email
) {}
