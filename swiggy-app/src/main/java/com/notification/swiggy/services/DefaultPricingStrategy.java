package com.notification.swiggy.services;

import com.notification.swiggy.entities.Cart;

public class DefaultPricingStrategy implements IPricingStrategy {
    @Override
    public double calculatePrice(Cart cart) {
        double total = 0.0;
        for (var dish : cart.getItems()) {
            total += dish.getPrice();
        }
        return total;
    }
}
