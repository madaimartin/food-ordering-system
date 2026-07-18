package com.mindtechapps.foodorderingsystem.domain.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
    @Schema(
            description = "Username",
            example = "john.doe"
    )
    @NotBlank(message = "Username is required")
    String username,

    @Schema(
            description = "User password",
            example = "password123"
    )
    @NotBlank(message = "Password is required")
    String password
) {}