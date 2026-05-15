package com.notification.swiggy.entities;

import lombok.Data;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
@ToString
@Slf4j
public class Cart {

    private String cartId;
    private Customer customer;
    private List<Dish> items;
    private Restaurant restaurant;

    public Cart(Customer customer, Restaurant restaurant) {
        this.cartId = UUID.randomUUID().toString();
        this.customer = customer;
        this.restaurant = restaurant;
        this.items = new ArrayList<>();
    }

    public void addItem(Dish dish) {
        log.info("Adding item to cart {}", dish);
        items.add(dish);
    }
    public void removeItem(Dish dish) {
        log.info("Removing item from cart {}", dish);
        items.remove(dish);
    }


}
