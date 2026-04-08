package com.courierconnect.menu;

import com.courierconnect.controller.AdminLoginController;
import java.util.Scanner;

public class LoginMenu {

    private final Scanner scanner = new Scanner(System.in);
    private final AdminLoginController loginController = new AdminLoginController();

    public boolean showLogin() {
        System.out.println("\n=== ADMIN LOGIN ===");

        System.out.print("Username: ");
        String username = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        return loginController.login(username, password);
    }
}