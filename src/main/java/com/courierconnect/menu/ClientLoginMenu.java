package com.courierconnect.menu;

import com.courierconnect.controller.ClientLoginController;
import com.courierconnect.model.ClientCompany;

import java.util.Scanner;

public class ClientLoginMenu {

    private final ClientLoginController loginController = new ClientLoginController();
    private final Scanner scanner = new Scanner(System.in);

    public ClientCompany showLogin() {
        System.out.println("=== Client Login ===");
        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        ClientCompany client = loginController.login(email, password);

        if (client == null) {
            System.out.println("Invalid email or password.");
        }

        return client;
    }
}