package com.mindtechapps.foodorderingsystem.domain.order.service;

import com.mindtechapps.foodorderingsystem.domain.menuitem.exceptions.MenuItemNotFoundException;
import com.mindtechapps.foodorderingsystem.domain.menuitem.model.MenuItem;
import com.mindtechapps.foodorderingsystem.domain.menuitem.repository.MenuItemRepository;
import com.mindtechapps.foodorderingsystem.domain.order.dto.CreateOrderRequest;
import com.mindtechapps.foodorderingsystem.domain.order.dto.CustomerResponse;
import com.mindtechapps.foodorderingsystem.domain.order.dto.OrderDetailsResponse;
import com.mindtechapps.foodorderingsystem.domain.order.dto.UpdateOrderStatusRequest;
import com.mindtechapps.foodorderingsystem.domain.order.enums.OrderStatus;
import com.mindtechapps.foodorderingsystem.domain.order.exceptions.OrderNotFoundException;
import com.mindtechapps.foodorderingsystem.domain.order.model.Order;
import com.mindtechapps.foodorderingsystem.domain.order.repository.OrderRepository;
import com.mindtechapps.foodorderingsystem.domain.orderitem.dto.OrderItemResponse;
import com.mindtechapps.foodorderingsystem.domain.orderitem.model.OrderItem;
import com.mindtechapps.foodorderingsystem.domain.restaurant.dto.RestaurantOrderResponse;
import com.mindtechapps.foodorderingsystem.domain.restaurant.exception.RestaurantNotFoundException;
import com.mindtechapps.foodorderingsystem.domain.restaurant.model.Restaurant;
import com.mindtechapps.foodorderingsystem.domain.restaurant.repository.RestaurantRepository;
import com.mindtechapps.foodorderingsystem.domain.user.exception.UserNotFoundException;
import com.mindtechapps.foodorderingsystem.domain.user.model.User;
import com.mindtechapps.foodorderingsystem.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final RestaurantRepository restaurantRepository;
    private final MenuItemRepository menuItemRepository;

    public OrderDetailsResponse createOrder(CreateOrderRequest request) {
        User customer = userRepository
                .findById(request.customerId())
                .orElseThrow(() -> new UserNotFoundException(request.customerId()));

        Restaurant restaurant = restaurantRepository
                .findById(request.restaurantId())
                .orElseThrow(() -> new RestaurantNotFoundException(request.restaurantId()));

        Order order = Order.builder()
                .customer(customer)
                .restaurant(restaurant)
                .status(OrderStatus.RECEIVED)
                .createdAt(LocalDateTime.now())
                .build();

        List<OrderItem> orderItems =
                request.items()
                        .stream()
                        .map(itemRequest -> {
                            MenuItem menuItem = menuItemRepository
                                    .findById(itemRequest.itemId())
                                    .orElseThrow(() -> new MenuItemNotFoundException(itemRequest.itemId()));

                            OrderItem item = OrderItem.builder()
                                    .order(order)
                                    .menuItem(menuItem)
                                    .quantity(itemRequest.quantity())
                                    .specialInstructions(itemRequest.specialInstructions())
                                    .build();

                            return item;
                        })
                        .toList();

        order.setItems(orderItems);

        Order savedOrder = orderRepository.save(order);

        return mapToDetailsResponse(savedOrder);
    }

    @Transactional(readOnly = true)
    public List<RestaurantOrderResponse> findRestaurantOrders(Long restaurantId) {
        return orderRepository
                .findByRestaurantId(restaurantId)
                .stream()
                .map(order ->
                        new RestaurantOrderResponse(
                                order.getId(),
                                order.getCustomer().getUsername(),
                                order.getStatus(),
                                order.getCreatedAt()
                        )
                )
                .toList();
    }

    public OrderDetailsResponse updateStatus(
            Long orderId,
            UpdateOrderStatusRequest request
    ) {
        Order order = findById(orderId);

        order.setStatus(request.status());
        Order updatedOrder = orderRepository.save(order);

        return mapToDetailsResponse(updatedOrder);
    }

    @Transactional(readOnly = true)
    public OrderDetailsResponse findOrderDetailsById(Long orderId) {
        Order order = findById(orderId);

        return mapToDetailsResponse(order);
    }

    private Order findById(Long orderId) {
        return orderRepository
                .findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));
    }

    private OrderDetailsResponse mapToDetailsResponse(Order order) {
        return new OrderDetailsResponse(
                order.getId(),
                order.getStatus().name(),
                order.getCreatedAt(),
                new CustomerResponse(
                        order.getCustomer().getId(),
                        order.getCustomer().getUsername(),
                        order.getCustomer().getEmail()
                ),
                order.getItems()
                        .stream()
                        .map(item ->
                                new OrderItemResponse(
                                        item.getId(),
                                        item.getMenuItem().getId(),
                                        item.getMenuItem().getName(),
                                        item.getQuantity(),
                                        item.getSpecialInstructions()
                                )
                        )
                        .toList()
        );
    }
}
