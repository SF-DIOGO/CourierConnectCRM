package com.courierconnect.menu;

import com.courierconnect.controller.CourierLoginController;
import com.courierconnect.model.Courier;

import java.util.Scanner;

public class CourierLoginMenu {

    private final CourierLoginController loginController = new CourierLoginController();
    private final Scanner scanner = new Scanner(System.in);

    public Courier showLogin() {
        System.out.println("=== Courier Login ===");
        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        Courier courier = loginController.login(email, password);

        if (courier == null) {
            System.out.println("Invalid email or password.");
        }

        return courier;
    }
}