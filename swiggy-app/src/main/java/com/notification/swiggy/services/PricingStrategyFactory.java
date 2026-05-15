package com.notification.swiggy.services;

import com.notification.swiggy.entities.Customer;

public class PricingStrategyFactory {
    public static IPricingStrategy getPricingStrategy(Customer customer){
        if(customer.isSwiggyOneMember()){
            return new DiscountPricingStrategy();
        } else{
            return new DefaultPricingStrategy();
        }
    }
}
