package com.courierconnect.controller;

import com.courierconnect.dao.PaymentDAO;
import com.courierconnect.model.Payment;

import java.util.List;
import java.util.Scanner;

public class PaymentController {

    private final PaymentDAO paymentDAO = new PaymentDAO();

    public void createPayment() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Courier ID: ");
        int courierId = Integer.parseInt(sc.nextLine());

        System.out.print("Client ID: ");
        int clientId = Integer.parseInt(sc.nextLine());

        System.out.print("Task ID: ");
        int taskId = Integer.parseInt(sc.nextLine());

        System.out.print("Payment Type: ");
        String paymentType = sc.nextLine();

        System.out.print("Amount: ");
        double amount = Double.parseDouble(sc.nextLine());

        Payment p = new Payment();
        p.setCourierId(courierId);
        p.setClientId(clientId);
        p.setTaskId(taskId);
        p.setPaymentType(paymentType);
        p.setAmount(amount);

        paymentDAO.create(p);

        System.out.println("Payment created successfully.");
    }

    public void listPayments() {
        List<Payment> payments = paymentDAO.findAll();

        if (payments.isEmpty()) {
            System.out.println("No payments found.");
            return;
        }

        for (Payment p : payments) {
            System.out.println(p);
        }
    }

    public void deletePayment() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Payment ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());

        paymentDAO.delete(id);

        System.out.println("Payment deleted.");
    }
}