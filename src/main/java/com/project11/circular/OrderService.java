package com.project11.circular;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;

@Component
public class OrderService {

    @Autowired
    private PaymentService paymentService;
    
    public OrderService(@Lazy PaymentService paymentService) {
    	this.paymentService = paymentService;
        System.out.println("Object is created");
    }

    public void placeOrder() {
        paymentService.pay();

        // call here
        getOrderDetails();

        System.out.println("Order placed");
    }
    
    @PostConstruct
    public void display() {
    	System.out.println("Object created successfully");
    }

    public void getOrderDetails() {
        System.out.println("Order Details");
    }
}
