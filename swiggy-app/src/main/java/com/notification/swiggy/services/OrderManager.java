package com.notification.swiggy.services;

import com.notification.swiggy.entities.Cart;
import com.notification.swiggy.entities.Customer;
import com.notification.swiggy.entities.DeliveryAgent;
import com.notification.swiggy.entities.Order;
import com.notification.swiggy.enums.OrderStatus;
import com.notification.swiggy.enums.PaymentStatus;
import com.notification.swiggy.exceptions.DeliveryAgentsFoundFound;
import lombok.extern.slf4j.Slf4j;

import java.sql.Timestamp;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Slf4j
public class OrderManager {

    private OrderManager() {
    }

    private static OrderManager instance;

    public static OrderManager getInstance() {
        if (instance == null) {
            synchronized (OrderManager.class) {
                if (instance == null) {
                    instance = new OrderManager();
                }
            }
        }
        return instance;
    }


    private Map<String, Order> ordersByIdMap;
    private Map<String, List<String>> customerOrderMap;

    public Order placeOrder(String cartId) {
        log.info("placing order for cart " + cartId);
        if (ordersByIdMap == null) {
            ordersByIdMap = new HashMap<>();
        }

        CartManager cartManager = CartManager.getInstance();
        DeliveryAgentManager deliveryAgentManager = DeliveryAgentManager.getInstance();
        CustomerManager customerManager = CustomerManager.getInstance();

        Cart cart = cartManager.getCartById(cartId);

        IPricingStrategy pricingStrategy = PricingStrategyFactory.getPricingStrategy(cart.getCustomer());
        double orderAmount = pricingStrategy.calculatePrice(cart);

        Order order = Order
                .builder()
                .orderId(UUID.randomUUID().toString())
                .dishes(cart.getItems())
                .customer(cart.getCustomer())
                .restaurant(cart.getRestaurant())
                .timestamp(new Timestamp(System.currentTimeMillis()))
                .paymentStatus(PaymentStatus.SUCCESS)
                .orderStatus(OrderStatus.PLACED)
                .totalAmount(orderAmount)
                .build();

        populateOrderByIdMap(order);
        populateCustomerOrderMap(cart.getCustomer(), order);
        log.info("Order placed successfully for cart " + cartId);

        // assigning delivery-agent to order...
        try {
            deliveryAgentManager.assignDeliveryAgent(order);
        } catch (DeliveryAgentsFoundFound e) {
            log.error("Cannot assign Delivery Partner - " + e.getMessage());
        }

        return order;
    }

    public void populateOrderByIdMap(Order order) {
        if (ordersByIdMap == null) {
            ordersByIdMap = new HashMap<>();
        }
        ordersByIdMap.put(order.getOrderId(), order);
    }

    public void populateCustomerOrderMap(Customer customer, Order order) {
        if (customerOrderMap == null) {
            customerOrderMap = new HashMap<>();
        }
        if (!customerOrderMap.containsKey(customer.getCustomerId())) {
            customerOrderMap.put(customer.getCustomerId(), new java.util.ArrayList<>());
        }
        customerOrderMap.get(customer.getCustomerId()).add(order.getOrderId());
    }

    public void updateOrderStatus(String orderId, OrderStatus orderStatus) {
        ordersByIdMap.get(orderId).setOrderStatus(orderStatus);
        log.info("Order status updated for cart " + orderId + " to " + orderStatus);
    }

    public void addAgentToOrder(String orderId, DeliveryAgent agent) {
        log.info("Assigning agent " + agent.getAgentName() + " to order " + orderId);
        ordersByIdMap.get(orderId).setDeliveryAgent(agent);
    }

    public List<Order> getOrderHistoryForCustomer(String customerId) {
        CustomerManager customerManager = CustomerManager.getInstance();
        log.info("Fetching orders for customer " + customerManager.getCustomerById(customerId).getCustomerName());
        List<String> orderIds = customerOrderMap.get(customerId);
        return orderIds.stream().map(orderId -> ordersByIdMap.get(orderId)).toList();
    }

    public void viewOrderhistoryForCustomer(String customerId) {
        List<Order> orders = getOrderHistoryForCustomer(customerId);
        for(Order order : orders) {
            log.info("OrderId: " + order.getOrderId() + " | Order Status: " + order.getOrderStatus() + " | Order Amount: " + order.getTotalAmount() +"\n");
        }
    }

}
