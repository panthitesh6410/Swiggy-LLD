package com.notification.swiggy.services;

import com.notification.swiggy.entities.Restaurant;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RestaurantManager {

    private RestaurantManager(){}
    private static RestaurantManager instance;
    public static RestaurantManager getInstance(){
        if(instance == null){
            synchronized (RestaurantManager.class){
                if(instance == null){
                    instance = new RestaurantManager();
                }
            }
        }
        return instance;
    }

    private Map<String, Restaurant> restaurantsById;

    public List<Restaurant> getAllRestaurants(){
        return restaurantsById.values().stream().toList();
    }

    public Restaurant getRestaurantByName(String restaurantName){
        return restaurantsById.values().stream()
                .filter(restaurant -> restaurant.getRestaurantName().equalsIgnoreCase(restaurantName))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));
    }

    public Restaurant getRestaurantById(String id){
        return restaurantsById.get(id);
    }

    public void addRestaurant(Restaurant restaurant){
        if(restaurantsById == null){
            restaurantsById = new HashMap<>();
        }
        restaurantsById.put(restaurant.getRestaurantId(), restaurant);
    }

}
