package com.mindtechapps.foodorderingsystem.domain.menuitem.exceptions;

import lombok.Getter;

@Getter
public class MenuItemNotFoundException extends RuntimeException {
    public MenuItemNotFoundException(Long menuItemId) {
        super("Menu item not found with ID = " + menuItemId);
    }

}
