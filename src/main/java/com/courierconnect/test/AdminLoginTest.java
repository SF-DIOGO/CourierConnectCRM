package com.courierconnect.test;

import com.courierconnect.controller.AdminLoginController;

public class AdminLoginTest {
    public static void main(String[] args) {

        AdminLoginController loginController = new AdminLoginController();

        String username = "admin";   // replace with your DB value
        String password = "1234";    // replace with your DB value

        boolean success = loginController.login(username, password);

        if (success) {
            System.out.println("Login successful!");
        } else {
            System.out.println("Invalid username or password.");
        }
    }
}