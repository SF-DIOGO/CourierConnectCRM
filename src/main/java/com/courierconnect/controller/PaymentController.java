package com.courierconnect.controller;

import com.courierconnect.dao.PaymentDAO;
import com.courierconnect.model.Payment;

import java.util.Scanner;

public class PaymentController {

    private final PaymentDAO paymentDAO = new PaymentDAO();
    private final Scanner scanner = new Scanner(System.in);

    public void createPayment() {
        Payment payment = new Payment();

        System.out.print("Task ID: ");
        payment.setTaskId(Integer.parseInt(scanner.nextLine()));

        System.out.print("Amount: ");
        payment.setAmount(Double.parseDouble(scanner.nextLine()));

        System.out.print("Payment Method (Card / Cash / Transfer): ");
        payment.setPaymentMethod(scanner.nextLine());

        paymentDAO.create(payment);
        System.out.println("Payment created successfully.");
    }

    public void listPayments() {
        System.out.println("\n=== ALL PAYMENTS ===");
        paymentDAO.findAll().forEach(System.out::println);
    }

    public void deletePayment() {
        System.out.print("Payment ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine());

        paymentDAO.delete(id);
        System.out.println("Payment deleted successfully.");
    }
}