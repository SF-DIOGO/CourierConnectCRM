package com.courierconnect.menu;

import com.courierconnect.model.ClientCompany;
import com.courierconnect.model.Courier;
import com.courierconnect.service.ClientCompanyService;
import com.courierconnect.service.CourierService;

import java.util.Scanner;

public class MainMenu {

    private final Scanner scanner = new Scanner(System.in);
    private final ClientCompanyService clientService = new ClientCompanyService();
    private final CourierService courierService = new CourierService();

    private final ClientMenu clientMenu = new ClientMenu();
    private final CourierMenu courierMenu = new CourierMenu();
    private final AdminMenu adminMenu = new AdminMenu();

    public void show() {
        boolean running = true;

        while (running) {
            System.out.println("=== MAIN MENU ===");
            System.out.println("1. Client Login");
            System.out.println("2. Courier Login");
            System.out.println("3. Admin Login");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    clientLogin();
                    break;
                case "2":
                    courierLogin();
                    break;
                case "3":
                    adminLogin();
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void clientLogin() {
        System.out.print("Client email: ");
        String email = scanner.nextLine();

        ClientCompany client = clientService.findByEmail(email);
        if (client == null) {
            System.out.println("Client not found.");
            return;
        }

        clientMenu.showMenu(client);
    }

    private void courierLogin() {
        System.out.print("Courier email: ");
        String email = scanner.nextLine();

        Courier courier = courierService.findByEmail(email);

        if (courier == null) {
            System.out.println("Courier not found.");
            return;
        }

        courierMenu.showMenu(courier.getCourierId());
    }

    private void adminLogin() {
        // simples, sem autenticação
        adminMenu.showMenu();
    }
}