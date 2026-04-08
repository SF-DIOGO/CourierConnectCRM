package com.courierconnect.menu;

import com.courierconnect.model.ClientCompany;
import com.courierconnect.model.Courier;

import java.util.Scanner;

public class MainMenu {

    private final Scanner scanner = new Scanner(System.in);
    private final ClientLoginMenu clientLoginMenu = new ClientLoginMenu();
    private final CourierLoginMenu courierLoginMenu = new CourierLoginMenu();
    private final ClientMenu clientMenu = new ClientMenu();
    private final CourierMenu courierMenu = new CourierMenu();
    private final AdminMenu adminMenu = new AdminMenu();

    public void showMenu() {

        boolean running = true;

        while (running) {
            System.out.println("=== MAIN MENU ===");
            System.out.println("1. Client Login");
            System.out.println("2. Courier Login");
            System.out.println("3. Admin Menu");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    ClientCompany client = clientLoginMenu.showLogin();
                    if (client != null) {
                        clientMenu.showMenu(client);
                    }
                    break;

                case "2":
                    Courier courier = courierLoginMenu.showLogin();
                    if (courier != null) {
                        courierMenu.showMenu(courier);
                    }
                    break;

                case "3":
                    adminMenu.showMenu();
                    break;

                case "0":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}