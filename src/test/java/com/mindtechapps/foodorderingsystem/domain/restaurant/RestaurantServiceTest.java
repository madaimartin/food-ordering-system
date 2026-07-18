package com.mindtechapps.foodorderingsystem.domain.restaurant;

import com.mindtechapps.foodorderingsystem.domain.menuitem.dto.MenuItemResponse;
import com.mindtechapps.foodorderingsystem.domain.menuitem.model.MenuItem;
import com.mindtechapps.foodorderingsystem.domain.restaurant.dto.RestaurantDetailsResponse;
import com.mindtechapps.foodorderingsystem.domain.restaurant.dto.RestaurantListResponse;
import com.mindtechapps.foodorderingsystem.domain.restaurant.exception.RestaurantNotFoundException;
import com.mindtechapps.foodorderingsystem.domain.restaurant.model.Restaurant;
import com.mindtechapps.foodorderingsystem.domain.restaurant.repository.RestaurantRepository;
import com.mindtechapps.foodorderingsystem.domain.restaurant.service.RestaurantService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class RestaurantServiceTest {

    @Mock
    private RestaurantRepository restaurantRepository;

    @InjectMocks
    private RestaurantService restaurantService;

    @Test
    void findAll_returnsRestaurantList() {

        Restaurant restaurant1 = Restaurant.builder()
                .id(1L)
                .name("Bella Italia")
                .description("Italian cuisine")
                .build();

        Restaurant restaurant2 = Restaurant.builder()
                .id(2L)
                .name("Burger House")
                .description("Burgers")
                .build();

        when(restaurantRepository.findAll())
                .thenReturn(List.of(restaurant1, restaurant2));

        List<RestaurantListResponse> result = restaurantService.findAll();

        assertEquals(2, result.size());

        assertEquals(1L, result.get(0).id());
        assertEquals("Bella Italia", result.get(0).name());

        assertEquals(2L, result.get(1).id());
        assertEquals("Burger House", result.get(1).name());

        verify(restaurantRepository).findAll();
    }

    @Test
    void findById_existingRestaurant_returnsDetailsResponse() {

        MenuItem pizza = MenuItem.builder()
                .id(1L)
                .name("Pizza")
                .description("Margherita")
                .price(BigDecimal.valueOf(8.90))
                .available(true)
                .build();

        MenuItem pasta = MenuItem.builder()
                .id(2L)
                .name("Carbonara")
                .description("Classic")
                .price(BigDecimal.valueOf(10.50))
                .available(true)
                .build();

        Restaurant restaurant = Restaurant.builder()
                .id(1L)
                .name("Bella Italia")
                .description("Italian cuisine")
                .address("Budapest")
                .phone("+36 30 111 2233")
                .menu(List.of(pizza, pasta))
                .build();

        when(restaurantRepository.findById(1L))
                .thenReturn(Optional.of(restaurant));

        RestaurantDetailsResponse result = restaurantService.findById(1L);

        assertEquals(1L, result.id());
        assertEquals("Bella Italia", result.name());
        assertEquals("Budapest", result.address());

        assertEquals(2, result.menu().size());

        assertEquals("Pizza", result.menu().getFirst().name());
        assertEquals(
                BigDecimal.valueOf(8.90),
                result.menu().getFirst().price());

        verify(restaurantRepository).findById(1L);
    }

    @Test
    void findById_nonExistingRestaurant_throwsException() {

        when(restaurantRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                RestaurantNotFoundException.class,
                () -> restaurantService.findById(1L)
        );
    }

    @Test
    void findMenuByRestaurantId_existingRestaurant_returnsMenuItems() {

        MenuItem pizza = MenuItem.builder()
                .id(1L)
                .name("Pizza")
                .description("Margherita")
                .price(BigDecimal.valueOf(8.90))
                .available(true)
                .build();

        MenuItem pasta = MenuItem.builder()
                .id(2L)
                .name("Carbonara")
                .description("Classic")
                .price(BigDecimal.valueOf(10.50))
                .available(false)
                .build();

        Restaurant restaurant = Restaurant.builder()
                .id(1L)
                .menu(List.of(pizza, pasta))
                .build();

        when(restaurantRepository.findById(1L))
                .thenReturn(Optional.of(restaurant));

        List<MenuItemResponse> result = restaurantService.findMenuByRestaurantId(1L);

        assertEquals(2, result.size());

        assertEquals("Pizza", result.get(0).name());
        assertTrue(result.get(0).available());

        assertEquals("Carbonara", result.get(1).name());
        assertFalse(result.get(1).available());

        verify(restaurantRepository).findById(1L);
    }

    @Test
    void findMenuByRestaurantId_nonExistingRestaurant_throwsException() {

        when(restaurantRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                RestaurantNotFoundException.class,
                () -> restaurantService.findMenuByRestaurantId(1L)
        );
    }
}
