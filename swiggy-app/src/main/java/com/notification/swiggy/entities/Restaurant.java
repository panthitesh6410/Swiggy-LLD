package com.notification.swiggy.entities;

import lombok.Data;
import lombok.ToString;

import java.util.UUID;

@Data
@ToString
public class Restaurant {
    private String restaurantId;
    private String restaurantName;
    private Address restaurantAddress;
    private String phoneNumber;
    private Menu menu;

    public Restaurant(String restaurantName, Address restaurantAddress, String phoneNumber, Menu menu) {
        this.restaurantId = UUID.randomUUID().toString();
        this.restaurantName = restaurantName;
        this.restaurantAddress = restaurantAddress;
        this.phoneNumber = phoneNumber;
        this.menu = menu;
    }
}
