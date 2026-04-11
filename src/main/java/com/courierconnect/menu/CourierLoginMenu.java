package com.courierconnect.menu;

import com.courierconnect.controller.CourierLoginController;
import com.courierconnect.model.Courier;

import java.util.Scanner;

public class CourierLoginMenu {

    private final Scanner scanner = new Scanner(System.in);
    private final CourierLoginController loginController = new CourierLoginController();

    public Courier showLogin() {

        System.out.print("Enter your email: ");
        String email = scanner.nextLine();

        Courier courier = loginController.login(email);

        if (courier == null) {
            System.out.println("Invalid email.");
            return null;
        }

        return courier;
    }
}