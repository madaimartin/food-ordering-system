package com.mindtechapps.foodorderingsystem.domain.order.controller;

import com.mindtechapps.foodorderingsystem.domain.order.dto.CreateOrderRequest;
import com.mindtechapps.foodorderingsystem.domain.order.dto.OrderDetailsResponse;
import com.mindtechapps.foodorderingsystem.domain.order.dto.UpdateOrderStatusRequest;
import com.mindtechapps.foodorderingsystem.domain.order.service.OrderService;
import com.mindtechapps.foodorderingsystem.domain.restaurant.dto.RestaurantOrderResponse;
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
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@Tag(
        name = "Orders",
        description = "Order management operations"
)
public class OrderController {
    private final OrderService orderService;

    @Operation(
            summary = "Create a new order",
            description = """
                    Allows a customer to place an order.
                    
                    The order contains menu items from a selected restaurant.
                    """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Order successfully created",
                    content = @Content(
                            schema = @Schema(
                                    implementation = OrderDetailsResponse.class
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid order data"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Customer, restaurant or menu item not found"
            )
    })
    @PreAuthorize("hasRole('CUSTOMER')")
    @PostMapping
    public ResponseEntity<OrderDetailsResponse> createOrder(
            @Valid @RequestBody CreateOrderRequest request) {

        OrderDetailsResponse response = orderService.createOrder(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @Operation(
            summary = "Get restaurant orders",
            description = """
                    Returns all orders placed with the specified restaurant.
                    """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Orders returned"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Restaurant not found"
            )
    })
    @PreAuthorize("hasRole('RESTAURANT')")
    @GetMapping
    public ResponseEntity<List<RestaurantOrderResponse>> findRestaurantOrders(
            @RequestParam Long restaurantId) {

        List<RestaurantOrderResponse> response = orderService.findRestaurantOrders(restaurantId);

        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Update order status",
            description = """
                Updates the status of an existing order.
                
                Valid statuses are:
                RECEIVED, PREPARING, READY, DELIVERED.
                """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Order status successfully updated",
                    content = @Content(
                            schema = @Schema(
                                    implementation = OrderDetailsResponse.class
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid status value"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Order not found"
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "User does not have permission to update orders"
            )
    })
    @PreAuthorize("hasRole('RESTAURANT')")
    @PatchMapping("/{id}")
    public ResponseEntity<OrderDetailsResponse> updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateOrderStatusRequest request
    ) {
        OrderDetailsResponse response = orderService.updateStatus(id, request);
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Get order details",
            description = """
                Returns the details of an order by ID.
                
                The response includes customer information
                and the ordered items.
                """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Order details returned",
                    content = @Content(
                            schema = @Schema(
                                    implementation = OrderDetailsResponse.class
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Order not found"
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "User does not have permission to view orders"
            )
    })
    @PreAuthorize("hasRole('RESTAURANT')")
    @GetMapping("/{id}")
    public ResponseEntity<OrderDetailsResponse> findOrderDetailsById(
            @PathVariable Long id
    ) {
        OrderDetailsResponse response = orderService.findOrderDetailsById(id);
        return ResponseEntity.ok(response);
    }
}
