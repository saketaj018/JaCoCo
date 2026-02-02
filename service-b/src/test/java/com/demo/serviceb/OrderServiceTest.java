package com.demo.serviceb;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {

    @Test
    void testDiscount() {
        OrderService service = new OrderService();

        assertEquals(20, service.calculateDiscount(1500));
        assertEquals(10, service.calculateDiscount(700));
        assertEquals(0, service.calculateDiscount(200));
    }

    @Test
    void testPremium() {
        OrderService service = new OrderService();
        assertTrue(service.isPremiumCustomer(10));
        assertFalse(service.isPremiumCustomer(2));
    }
}
