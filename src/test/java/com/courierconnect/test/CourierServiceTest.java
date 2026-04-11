package com.courierconnect.test;

import com.courierconnect.model.Courier;
import com.courierconnect.service.CourierService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CourierServiceTest {

    private final CourierService service = new CourierService();

    @Test
    public void testFindCourierByEmail() {
        Courier c = service.findByEmail("courier@example.com");
        Assertions.assertNotNull(c);
    }

    @Test
    public void testWeeklyPaymentCalculation() {
        double payment = service.calculateWeeklyPayment(1);
        Assertions.assertTrue(payment >= 0);
    }
}