package org.example;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class PaymentService {
    private OrderService orderService;
    public PaymentService(OrderService orderService) {
        this.orderService = orderService;
        System.out.println("Payment Service Created");
    }
    public void pay(){
        System.out.println("Payment Sucess  Started");
    }
    public void getOrders(){
        System.out.println("Order Placed");
    }
}
