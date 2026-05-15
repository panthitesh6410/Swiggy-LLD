package com.notification.swiggy.services;

import com.notification.swiggy.entities.Cart;
import com.notification.swiggy.entities.Customer;
import com.notification.swiggy.entities.Dish;
import com.notification.swiggy.entities.Restaurant;
import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Slf4j
public class CartManager {

    private CartManager(){}
    private static CartManager instance;
    public static CartManager getInstance(){
        if(instance == null){
            synchronized (CartManager.class){
                if(instance == null){
                    instance = new CartManager();
                }
            }
        }
        return instance;
    }

    private Map<String, Cart> cartsById;
    private Map<String, List<String>> customerCartMap;

    public Cart getCartById(String cartId){
        if(cartsById.containsKey(cartId)){
            return cartsById.get(cartId);
        }
        throw new RuntimeException("Cart not found");
    }

    public Cart createCart(String customerId, String restaurantId){
        RestaurantManager restaurantManager = RestaurantManager.getInstance();
        CustomerManager customerManager = CustomerManager.getInstance();

        Customer customer = customerManager.getCustomerById(customerId);
        Restaurant restaurant = restaurantManager.getRestaurantById(restaurantId);
        Cart cart = new Cart(customer, restaurant);
        populateCartByIdMap(cart);
        populateCustomerCartMap(customer, cart);
        log.info("Cart created with id: "+cart.getCartId());
        return cart;
    }
    private void populateCartByIdMap(Cart cart){
        if(cartsById == null){
            cartsById = new HashMap<>();
        }
        cartsById.put(cart.getCartId(), cart);
    }

    private void populateCustomerCartMap(Customer customer, Cart cart){
        if(customerCartMap == null){
            customerCartMap = new HashMap<>();
        }
        if(!customerCartMap.containsKey(customer.getCustomerId())) {
            customerCartMap.put(customer.getCustomerId(), new java.util.ArrayList<>());
        }
        customerCartMap.get(customer.getCustomerId()).add(cart.getCartId());
    }

    public void addItemToCart(String cartId, Dish dish){
        cartsById.get(cartId).getItems().add(dish);
    }

    public void removeItemFromCart(String cartId, Dish dish){
        cartsById.get(cartId).getItems().remove(dish);
    }

    public double calculateTotalPrice(String cartId){
        Cart cart = cartsById.get(cartId);
        return cart.getItems().stream().mapToDouble(Dish::getPrice).sum();
    }

    public void getCartSummary(String cartId){
        Cart cart = cartsById.get(cartId);
        log.info("Cart Summary: \n"+cart.toString());
    }
}
