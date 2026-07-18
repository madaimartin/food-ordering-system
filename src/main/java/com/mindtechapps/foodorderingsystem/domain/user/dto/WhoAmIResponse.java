package com.mindtechapps.foodorderingsystem.domain.user.dto;

import lombok.Builder;

@Builder
public record WhoAmIResponse(
        Long id,
        String username,
        String email,
        String role
) {}
