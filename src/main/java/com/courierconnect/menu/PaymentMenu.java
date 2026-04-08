package com.courierconnect.menu;

import com.courierconnect.controller.PaymentController;
import java.util.Scanner;

public class PaymentMenu {

    private final PaymentController paymentController = new PaymentController();
    private final Scanner scanner = new Scanner(System.in);

    public void show() {

        while (true) {
            System.out.println("\n=== PAYMENT MENU ===");
            System.out.println("1. Create Payment");
            System.out.println("2. List Payments");
            System.out.println("3. Delete Payment");
            System.out.println("0. Back");
            System.out.print("Choose an option: ");

            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    paymentController.createPayment();
                    break;
                case "2":
                    paymentController.listPayments();
                    break;
                case "3":
                    paymentController.deletePayment();
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}