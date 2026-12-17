package com.project11.circular;

import org.springframework.context.annotation.Lazy;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class PaymentService {

//    @Autowired
//    private OrderService orderService;

//    public PaymentService(OrderService orderService) {
//        this.orderService = orderService;
//    }
    public void pay() {
        System.out.println("Payment done");

        // Not its responsibility
        //orderService.getOrderDetails();
    }

	public PaymentService() {
		super();
		System.out.println("Payment Object");
	}
}
