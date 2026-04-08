package com.courierconnect.test;

import com.courierconnect.model.Payment;
import com.courierconnect.service.PaymentService;

import java.time.LocalDate;

public class PaymentServiceTest {

    public static void main(String[] args) {

        PaymentService service = new PaymentService();

        Payment payment = new Payment();
        payment.setCourierId(2);
        payment.setAmount(150.0);
        payment.setPaymentDate(LocalDate.parse("08-01-2026"));

        service.createPayment(payment);

        System.out.println("=== All Payments ===");
        service.getAllPayments().forEach(System.out::println);
    }
}