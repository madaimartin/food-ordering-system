package com.mindtechapps.foodorderingsystem.domain.user.dto;

import lombok.Builder;

@Builder
public record AuthResponse(
    String token,
    Long id,
    String username,
    String email,
    String role
) {}