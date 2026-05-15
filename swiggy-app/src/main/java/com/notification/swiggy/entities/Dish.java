package com.notification.swiggy.entities;

import com.notification.swiggy.enums.FoodType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

@Data
@ToString
@AllArgsConstructor
public class Dish {
    private String dishName;
    private String description;
    private double price;
    private FoodType foodType;
}
