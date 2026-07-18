package com.mindtechapps.foodorderingsystem.domain.user.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Builder
public record UserRegisterResponse(
        Long id,
        String username,
        String email,
        String role
) {}