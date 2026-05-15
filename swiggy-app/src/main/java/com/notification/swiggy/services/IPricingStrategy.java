package com.notification.swiggy.services;

import com.notification.swiggy.entities.Cart;

public interface IPricingStrategy {
    double calculatePrice(Cart cart);
}
