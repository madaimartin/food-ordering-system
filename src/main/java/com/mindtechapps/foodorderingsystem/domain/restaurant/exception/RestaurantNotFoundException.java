package com.mindtechapps.foodorderingsystem.domain.restaurant.exception;

import lombok.Getter;

@Getter
public class RestaurantNotFoundException extends RuntimeException {
    public RestaurantNotFoundException(Long restaurantId) {
        super("Restaurant not found with ID = " + restaurantId);
    }

}
