package com.notification.swiggy.services;

import com.notification.swiggy.entities.Cart;

public class DiscountPricingStrategy implements IPricingStrategy{
    @Override
    public double calculatePrice(Cart cart) {
        double total = 0.0;
        for (var dish : cart.getItems()) {
            total += dish.getPrice();
        }
        // Apply a flat 10% discount
        return total * 0.9;
    }
}
