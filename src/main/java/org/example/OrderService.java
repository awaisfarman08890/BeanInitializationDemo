package org.example;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class OrderService {
    private PaymentService payment;
    public OrderService(@Lazy PaymentService payment) {
        this.payment = payment;
        System.out.println("Order Service Created");
    }
    public void placeOrder() {
        payment.pay();
        System.out.println("Order Placed");
    }
    public void getOrders(){
        System.out.println("All Order ");
    }
}
