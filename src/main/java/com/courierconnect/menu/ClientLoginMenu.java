package com.courierconnect.menu;

import com.courierconnect.controller.ClientLoginController;
import com.courierconnect.model.ClientCompany;

import java.util.Scanner;

public class ClientLoginMenu {

    private final ClientLoginController loginController = new ClientLoginController();

    public ClientCompany showLogin() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        ClientCompany client = loginController.login(email, password);

        if (client == null) {
            System.out.println("Invalid email or password.");
            return null;
        }

        return client;
    }
}