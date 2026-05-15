package com.notification.swiggy.services;

import com.notification.swiggy.entities.Customer;

import java.util.HashMap;
import java.util.Map;

public class CustomerManager {

    private CustomerManager(){}
    private static CustomerManager instance;
    public static CustomerManager getInstance(){
        if(instance == null){
            synchronized (CustomerManager.class){
                if(instance == null){
                    instance = new CustomerManager();
                }
            }
        }
        return instance;
    }

    private Map<String, Customer> customersById;

    public void addCustomer(Customer customer){
        if(customersById == null){
            customersById = new HashMap<>();
        }
        customersById.put(customer.getCustomerId(), customer);
    }

    public Customer getCustomerById(String customerId){
        return customersById.get(customerId);
    }

}
