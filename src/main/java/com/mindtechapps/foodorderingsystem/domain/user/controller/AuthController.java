package com.mindtechapps.foodorderingsystem.domain.user.controller;

import com.mindtechapps.foodorderingsystem.domain.user.dto.AuthResponse;
import com.mindtechapps.foodorderingsystem.domain.user.dto.LoginRequest;
import com.mindtechapps.foodorderingsystem.domain.user.dto.UserRegisterRequest;
import com.mindtechapps.foodorderingsystem.domain.user.dto.UserRegisterResponse;
import com.mindtechapps.foodorderingsystem.domain.user.dto.WhoAmIResponse;
import com.mindtechapps.foodorderingsystem.domain.user.model.User;
import com.mindtechapps.foodorderingsystem.domain.user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(
        name = "Authentication",
        description = "Registration and login operations"
)
public class AuthController {

    private final UserService userService;

    @Operation(
            summary = "Authenticate user",
            description = """
                    Login with username and password.
                    
                    Returns authenticated user information.
                    """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Successfully authenticated",
                    content = @Content(
                            schema = @Schema(
                                    implementation = AuthResponse.class
                            )
                    )
            ),

            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request"
            ),

            @ApiResponse(
                    responseCode = "401",
                    description = "Invalid credentials"
            )
    })
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @Valid @RequestBody LoginRequest request) {

        AuthResponse response = userService.login(request);

        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Register new user",
            description = """
                    Creates a new user account.
                    
                    Username and email must be unique.
                    """
    )
    @ApiResponses({

            @ApiResponse(
                    responseCode = "201",
                    description = "User successfully created",
                    content = @Content(
                            schema = @Schema(
                                    implementation = UserRegisterResponse.class
                            )
                    )
            ),

            @ApiResponse(
                    responseCode = "400",
                    description = "Validation failed"
            ),

            @ApiResponse(
                    responseCode = "409",
                    description = "User already exists"
            )
    })
    @PostMapping("/register")
    public ResponseEntity<UserRegisterResponse> register(
            @Valid @RequestBody UserRegisterRequest userRegisterRequest) {

        User user = userService.registerUser(userRegisterRequest);

        UserRegisterResponse response = UserRegisterResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .role(user.getRole().name())
                .build();

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @Operation(
            summary = "Get current authenticated user",
            description = """
                Returns information about the currently authenticated user.
                """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Current user returned",
                    content = @Content(
                            schema = @Schema(
                                    implementation = WhoAmIResponse.class
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "User is not authenticated"
            )
    })
    @GetMapping("/who-am-i")
    public ResponseEntity<WhoAmIResponse> whoAmI(
            Authentication authentication) {

        User user = userService.findByUsername(authentication.getName());

        WhoAmIResponse response = WhoAmIResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .role(user.getRole().name())
                .build();

        return ResponseEntity.ok(response);
    }
}
