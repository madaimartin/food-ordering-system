package com.mindtechapps.foodorderingsystem.domain.order;

import com.mindtechapps.foodorderingsystem.domain.menuitem.exceptions.MenuItemNotFoundException;
import com.mindtechapps.foodorderingsystem.domain.menuitem.model.MenuItem;
import com.mindtechapps.foodorderingsystem.domain.menuitem.repository.MenuItemRepository;
import com.mindtechapps.foodorderingsystem.domain.order.dto.CreateOrderRequest;
import com.mindtechapps.foodorderingsystem.domain.order.dto.OrderDetailsResponse;
import com.mindtechapps.foodorderingsystem.domain.order.dto.UpdateOrderStatusRequest;
import com.mindtechapps.foodorderingsystem.domain.order.enums.OrderStatus;
import com.mindtechapps.foodorderingsystem.domain.order.exceptions.OrderNotFoundException;
import com.mindtechapps.foodorderingsystem.domain.order.model.Order;
import com.mindtechapps.foodorderingsystem.domain.order.repository.OrderRepository;
import com.mindtechapps.foodorderingsystem.domain.order.service.OrderService;
import com.mindtechapps.foodorderingsystem.domain.orderitem.dto.CreateOrderItemRequest;
import com.mindtechapps.foodorderingsystem.domain.restaurant.dto.RestaurantOrderResponse;
import com.mindtechapps.foodorderingsystem.domain.restaurant.exception.RestaurantNotFoundException;
import com.mindtechapps.foodorderingsystem.domain.restaurant.model.Restaurant;
import com.mindtechapps.foodorderingsystem.domain.restaurant.repository.RestaurantRepository;
import com.mindtechapps.foodorderingsystem.domain.user.exception.UserNotFoundException;
import com.mindtechapps.foodorderingsystem.domain.user.model.User;
import com.mindtechapps.foodorderingsystem.domain.user.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private RestaurantRepository restaurantRepository;

    @Mock
    private MenuItemRepository menuItemRepository;

    @InjectMocks
    private OrderService orderService;

    @Test
    void createOrder_validRequest_returnsOrderDetails() {

        User customer = User.builder()
                .id(1L)
                .username("martin")
                .email("martin@example.com")
                .build();

        Restaurant restaurant = Restaurant.builder()
                .id(1L)
                .name("Bella Italia")
                .build();

        MenuItem pizza = MenuItem.builder()
                .id(1L)
                .name("Pizza")
                .build();

        CreateOrderRequest request = new CreateOrderRequest(
                1L,
                1L,
                List.of(
                        new CreateOrderItemRequest(
                                1L,
                                2,
                                "Extra cheese"
                        )
                )
        );

        when(userRepository.findById(1L))
                .thenReturn(Optional.of(customer));

        when(restaurantRepository.findById(1L))
                .thenReturn(Optional.of(restaurant));

        when(menuItemRepository.findById(1L))
                .thenReturn(Optional.of(pizza));

        when(orderRepository.save(any(Order.class)))
                .thenAnswer(invocation -> {

                    Order order = invocation.getArgument(0);
                    order.setId(1L);

                    order.getItems().getFirst().setId(1L);

                    return order;
                });

        OrderDetailsResponse response = orderService.createOrder(request);

        assertEquals(1L, response.id());
        assertEquals("RECEIVED", response.status());

        assertEquals(1L, response.customer().id());
        assertEquals("martin", response.customer().username());

        assertEquals(1, response.items().size());
        assertEquals("Pizza", response.items().getFirst().itemName());

        verify(orderRepository).save(any(Order.class));
    }

    @Test
    void createOrder_customerNotFound_throwsException() {

        CreateOrderRequest request = new CreateOrderRequest(
                1L,
                1L,
                List.of()
        );

        when(userRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                UserNotFoundException.class,
                () -> orderService.createOrder(request)
        );
    }

    @Test
    void createOrder_restaurantNotFound_throwsException() {

        User customer = User.builder().id(1L).build();

        CreateOrderRequest request = new CreateOrderRequest(
                1L,
                1L,
                List.of()
        );

        when(userRepository.findById(1L))
                .thenReturn(Optional.of(customer));

        when(restaurantRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                RestaurantNotFoundException.class,
                () -> orderService.createOrder(request)
        );
    }

    @Test
    void createOrder_menuItemNotFound_throwsException() {

        User customer = User.builder().id(1L).build();

        Restaurant restaurant = Restaurant.builder()
                .id(1L)
                .build();

        CreateOrderRequest request = new CreateOrderRequest(
                1L,
                1L,
                List.of(
                        new CreateOrderItemRequest(
                                10L,
                                1,
                                ""
                        )
                )
        );

        when(userRepository.findById(1L))
                .thenReturn(Optional.of(customer));

        when(restaurantRepository.findById(1L))
                .thenReturn(Optional.of(restaurant));

        when(menuItemRepository.findById(10L))
                .thenReturn(Optional.empty());

        assertThrows(
                MenuItemNotFoundException.class,
                () -> orderService.createOrder(request)
        );
    }

    @Test
    void findRestaurantOrders_returnsOrders() {

        User customer = User.builder()
                .username("martin")
                .build();

        Order order = Order.builder()
                .id(1L)
                .customer(customer)
                .status(OrderStatus.RECEIVED)
                .createdAt(LocalDateTime.now())
                .build();

        when(orderRepository.findByRestaurantId(1L))
                .thenReturn(List.of(order));

        List<RestaurantOrderResponse> result = orderService.findRestaurantOrders(1L);

        assertEquals(1, result.size());
        assertEquals("martin", result.getFirst().customerName());

        verify(orderRepository).findByRestaurantId(1L);
    }

    @Test
    void updateStatus_existingOrder_updatesStatus() {

        User customer = User.builder()
                .id(1L)
                .username("martin")
                .email("martin@example.com")
                .build();

        Order order = Order.builder()
                .id(1L)
                .customer(customer)
                .status(OrderStatus.RECEIVED)
                .createdAt(LocalDateTime.now())
                .items(new ArrayList<>())
                .build();

        when(orderRepository.findById(1L))
                .thenReturn(Optional.of(order));

        when(orderRepository.save(any(Order.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        UpdateOrderStatusRequest request = new UpdateOrderStatusRequest(OrderStatus.READY);

        OrderDetailsResponse response =
                orderService.updateStatus(1L, request);

        assertEquals("READY", response.status());

        verify(orderRepository).save(order);
    }

    @Test
    void updateStatus_nonExistingOrder_throwsException() {

        when(orderRepository.findById(1L))
                .thenReturn(Optional.empty());

        UpdateOrderStatusRequest request =
                new UpdateOrderStatusRequest(OrderStatus.READY);

        assertThrows(
                OrderNotFoundException.class,
                () -> orderService.updateStatus(1L, request)
        );
    }

    @Test
    void findOrderDetails_existingOrder_returnsResponse() {

        User customer = User.builder()
                .id(1L)
                .username("martin")
                .email("martin@example.com")
                .build();

        Order order = Order.builder()
                .id(1L)
                .customer(customer)
                .status(OrderStatus.RECEIVED)
                .createdAt(LocalDateTime.now())
                .items(new ArrayList<>())
                .build();

        when(orderRepository.findById(1L))
                .thenReturn(Optional.of(order));

        OrderDetailsResponse response =
                orderService.findOrderDetailsById(1L);

        assertEquals(1L, response.id());
        assertEquals("RECEIVED", response.status());
    }

    @Test
    void findOrderDetails_nonExistingOrder_throwsException() {

        when(orderRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                OrderNotFoundException.class,
                () -> orderService.findOrderDetailsById(1L)
        );
    }
}
