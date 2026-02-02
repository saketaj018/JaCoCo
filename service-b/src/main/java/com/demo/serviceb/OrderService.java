package com.demo.serviceb;

public class OrderService {

    public int calculateDiscount(int price) {

        if (price > 1000) {
            return 20;
        } else if (price > 500) {
            return 10;
        } else {
            return 0;
        }
    }

    public boolean isPremiumCustomer(int orders) {
        return orders > 5;
    }
}
