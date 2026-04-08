package com.courierconnect.test;

import com.courierconnect.dao.PaymentDAO;
import com.courierconnect.model.Payment;

public class TestPayment {

    public static void main(String[] args) {

        PaymentDAO dao = new PaymentDAO();

        // CREATE PAYMENT
        Payment p = new Payment(
                // courierId
                // weekStart
                // weekEnd
                // daysWorked
                // totalAmount
        );

        dao.create(p);
        System.out.println("Payment created!");

        // LIST ALL PAYMENTS
        System.out.println("\n--- LIST OF PAYMENTS ---");
        // (Opcional: só funciona se você quiser implementar getAllPayments no futuro)
        // dao.getAllPayments().forEach(System.out::println);

        System.out.println("Test finished.");
    }
}