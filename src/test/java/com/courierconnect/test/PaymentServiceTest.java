package com.courierconnect.test;

import com.courierconnect.service.PaymentService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PaymentServiceTest {

    private final PaymentService service = new PaymentService();

    @Test
    public void testClientPaymentWithoutCourier() {

        int clientId = 1;
        int taskId = 10;
        double amount = 50.0;

        int paymentId = service.createClientPayment(clientId, taskId, amount, null);

        Assertions.assertEquals(-1, paymentId);
    }
}