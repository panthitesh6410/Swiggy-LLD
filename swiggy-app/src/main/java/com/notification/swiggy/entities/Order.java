package com.notification.swiggy.entities;

import com.notification.swiggy.enums.OrderStatus;
import com.notification.swiggy.enums.PaymentStatus;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.sql.Timestamp;
import java.util.List;
import java.util.UUID;

@Builder
@Data
@ToString
public class Order {

    private String orderId;
    private Customer customer;
    private Restaurant restaurant;
    private List<Dish> dishes;
    private double totalAmount;
    private DeliveryAgent deliveryAgent;
    private OrderStatus orderStatus;
    private Timestamp timestamp;
    private PaymentStatus paymentStatus;

}
