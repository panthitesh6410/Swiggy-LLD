package com.notification.swiggy.services;

import com.notification.swiggy.entities.*;
import com.notification.swiggy.enums.FoodType;

import java.util.List;

public class PrerequisiteScript {

    // Create and set all restaurants, menu and dishes.
    private final List<Dish> dishes = List.of(
            new Dish("Dosai", "Crispy Dosai from Andra", 120.00, FoodType.VEG),
            new Dish("Upma", "Flavourful Onion Upma", 80.00, FoodType.VEG),
            new Dish("Idli", "Soft and Steaming Idli", 60.00, FoodType.VEG)
    );

    private final Menu menu1 = new Menu(dishes);
    private final Menu menu2 = new Menu(dishes);

    private final Restaurant meghana = new Restaurant("Meghana Foods", new Address(), "8989430023", menu1);
    private final Restaurant nagarjuna = new Restaurant("Nagarjuna", new Address(), "8989430023", menu2);

    // create deliveryAgents and set.
    private final DeliveryAgent shah = new DeliveryAgent("Mohd. Shah", "7878094385");
    private final DeliveryAgent mukesh = new DeliveryAgent("Mukesh", "9878094311");

    public void initializeData() {
        RestaurantManager.getInstance().addRestaurant(meghana);
        RestaurantManager.getInstance().addRestaurant(nagarjuna);
        DeliveryAgentManager.getInstance().addDeliveryAgent(shah);
        DeliveryAgentManager.getInstance().addDeliveryAgent(mukesh);
    }
}
