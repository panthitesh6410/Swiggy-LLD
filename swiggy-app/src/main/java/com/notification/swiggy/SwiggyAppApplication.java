package com.notification.swiggy;

import com.notification.swiggy.entities.*;
import com.notification.swiggy.enums.OrderStatus;
import com.notification.swiggy.services.CartManager;
import com.notification.swiggy.services.CustomerManager;
import com.notification.swiggy.services.OrderManager;
import com.notification.swiggy.services.PrerequisiteScript;
import com.notification.swiggy.services.RestaurantManager;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@Slf4j
@SpringBootApplication
public class SwiggyAppApplication {

    public static void main(String[] args) {
        // SpringApplication.run(SwiggyAppApplication.class, args);

        log.info("Starting Swiggy Application");

        RestaurantManager restaurantManager = RestaurantManager.getInstance();
        CartManager cartManager = CartManager.getInstance();
        OrderManager orderManager = OrderManager.getInstance();
        CustomerManager customerManager = CustomerManager.getInstance();

        // Prerequisite script to setup restaurants and delivery agents.
        PrerequisiteScript init = new PrerequisiteScript();
        init.initializeData();

        // Customers signup:
        Customer hitesh = new Customer("Hitesh", "8989438834", new Address(), true);
        customerManager.addCustomer(hitesh);
        log.info(hitesh.getCustomerName() + " signed up successfully!");

        // Searching favourite restaurant and dishes in it:
        Restaurant favRest = restaurantManager.getRestaurantByName("Meghana Foods");
        log.info("Viewing Menu for " + favRest.getRestaurantName());
        for(Dish dish: favRest.getMenu().getDishes()){
            log.info(dish.getDishName() + " - " + dish.getPrice());
        }

        // Adding dishes to cart:
        Cart hiteshCart = cartManager.createCart(hitesh.getCustomerId(), favRest.getRestaurantId());
        hiteshCart.addItem(favRest.getMenu().getDishes().get(0));
        hiteshCart.addItem(favRest.getMenu().getDishes().get(1));
        hiteshCart.removeItem(favRest.getMenu().getDishes().get(1));
        cartManager.getCartSummary(hiteshCart.getCartId());

        // after success payment, placing order:
        Order orderDetails = orderManager.placeOrder(hiteshCart.getCartId());

        orderManager.updateOrderStatus(orderDetails.getOrderId(), OrderStatus.DELIVERED);

        // Fetch Order history for customer:
        orderManager.viewOrderhistoryForCustomer(hitesh.getCustomerId());

    }

}
