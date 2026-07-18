package com.mindtechapps.foodorderingsystem.domain.order.exceptions;

import lombok.Getter;

@Getter
public class OrderNotFoundException extends RuntimeException {
    public OrderNotFoundException(Long orderId) {
        super("Order not found with ID = " + orderId);
    }

}
