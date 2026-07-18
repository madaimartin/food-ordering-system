package com.mindtechapps.foodorderingsystem.domain.restaurant.service;

import com.mindtechapps.foodorderingsystem.domain.menuitem.dto.MenuItemResponse;
import com.mindtechapps.foodorderingsystem.domain.restaurant.dto.RestaurantDetailsResponse;
import com.mindtechapps.foodorderingsystem.domain.restaurant.dto.RestaurantListResponse;
import com.mindtechapps.foodorderingsystem.domain.restaurant.exception.RestaurantNotFoundException;
import com.mindtechapps.foodorderingsystem.domain.restaurant.model.Restaurant;
import com.mindtechapps.foodorderingsystem.domain.restaurant.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;

    public List<RestaurantListResponse> findAll() {

        return restaurantRepository.findAll()
                .stream()
                .map(restaurant ->
                        RestaurantListResponse.builder()
                                .id(restaurant.getId())
                                .name(restaurant.getName())
                                .description(restaurant.getDescription())
                                .build()
                )
                .toList();
    }

    public RestaurantDetailsResponse findById(Long id) {
        Restaurant restaurant = restaurantRepository
                .findById(id)
                .orElseThrow(() -> new RestaurantNotFoundException(id));

        List<MenuItemResponse> menu =
                restaurant.getMenu()
                        .stream()
                        .map(item ->
                                MenuItemResponse.builder()
                                        .id(item.getId())
                                        .name(item.getName())
                                        .description(item.getDescription())
                                        .price(item.getPrice())
                                        .available(item.isAvailable())
                                        .build()
                        )
                        .toList();

        return RestaurantDetailsResponse.builder()
                .id(restaurant.getId())
                .name(restaurant.getName())
                .description(restaurant.getDescription())
                .address(restaurant.getAddress())
                .phone(restaurant.getPhone())
                .menu(menu)
                .build();
    }

    public List<MenuItemResponse> findMenuByRestaurantId(Long restaurantId) {
        Restaurant restaurant = restaurantRepository
                .findById(restaurantId)
                .orElseThrow(() -> new RestaurantNotFoundException(restaurantId));

        return restaurant.getMenu()
                .stream()
                .map(item ->
                        MenuItemResponse.builder()
                                .id(item.getId())
                                .name(item.getName())
                                .description(item.getDescription())
                                .price(item.getPrice())
                                .available(item.isAvailable())
                                .build()
                )
                .toList();
    }
}
