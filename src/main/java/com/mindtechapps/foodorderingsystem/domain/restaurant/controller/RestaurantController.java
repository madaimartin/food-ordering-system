package com.mindtechapps.foodorderingsystem.domain.restaurant.controller;

import com.mindtechapps.foodorderingsystem.domain.menuitem.dto.MenuItemResponse;
import com.mindtechapps.foodorderingsystem.domain.restaurant.dto.RestaurantDetailsResponse;
import com.mindtechapps.foodorderingsystem.domain.restaurant.dto.RestaurantListResponse;
import com.mindtechapps.foodorderingsystem.domain.restaurant.service.RestaurantService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/restaurants")
@RequiredArgsConstructor
@Tag(
        name = "Restaurants",
        description = "Restaurant browsing operations"
)
public class RestaurantController {

    private final RestaurantService restaurantService;

    @Operation(
            summary = "Get all restaurants"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Restaurants returned"
    )
    @PreAuthorize("hasRole('CUSTOMER')")
    @GetMapping
    public ResponseEntity<List<RestaurantListResponse>> findAll() {
        return ResponseEntity.ok(restaurantService.findAll());
    }

    @Operation(
            summary = "Get restaurant details including menu"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Restaurant returned"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Restaurant not found"
            )
    })
    @PreAuthorize("hasRole('CUSTOMER')")
    @GetMapping("/{id}")
    public ResponseEntity<RestaurantDetailsResponse> findById(
            @PathVariable Long id) {

        return ResponseEntity.ok(restaurantService.findById(id));
    }

    @Operation(
            summary = "Get restaurant menu",
            description = """
                Returns the menu items of the specified restaurant.
                """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Menu returned"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Restaurant not found"
            )
    })
    @PreAuthorize("hasRole('CUSTOMER')")
    @GetMapping("/{id}/menu")
    public ResponseEntity<List<MenuItemResponse>> getMenu(
            @PathVariable Long id) {

        return ResponseEntity.ok(restaurantService.findMenuByRestaurantId(id));
    }
}