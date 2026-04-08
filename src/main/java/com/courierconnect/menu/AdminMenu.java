package com.courierconnect.menu;

import com.courierconnect.controller.AdminController;
import com.courierconnect.controller.DeliveryTaskController;
import com.courierconnect.dao.ClientCompanyDAO;
import com.courierconnect.dao.CourierDAO;
import com.courierconnect.model.ClientCompany;
import com.courierconnect.model.Courier;

import java.util.List;
import java.util.Scanner;

public class AdminMenu {

    private final Scanner scanner = new Scanner(System.in);
    private final AdminController adminController = new AdminController();
    private final DeliveryTaskController taskController = new DeliveryTaskController();
    private final ClientCompanyDAO clientDAO = new ClientCompanyDAO();
    private final CourierDAO courierDAO = new CourierDAO();

    public void showMenu() {
        boolean running = true;

        while (running) {
            System.out.println("=== ADMIN MENU ===");
            System.out.println("1. Create Client");
            System.out.println("2. Create Courier");
            System.out.println("3. List Clients");
            System.out.println("4. List Couriers");
            System.out.println("5. Create Delivery Task");
            System.out.println("0. Back");
            System.out.print("Choose an option: ");

            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    createClient();
                    break;

                case "2":
                    createCourier();
                    break;

                case "3":
                    listClients();
                    break;

                case "4":
                    listCouriers();
                    break;

                case "5":
                    createTask();
                    break;

                case "0":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void createClient() {
        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Address: ");
        String address = scanner.nextLine();

        System.out.print("Phone: ");
        String phone = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        adminController.createClient(name, address, phone, email, password);
    }

    private void createCourier() {
        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Vehicle Type: ");
        String vehicle = scanner.nextLine();

        System.out.print("Daily Rate: ");
        double rate = Double.parseDouble(scanner.nextLine());

        System.out.print("Phone: ");
        String phone = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        adminController.createCourier(name, vehicle, true, rate, phone, email, password);
    }

    private void listClients() {
        List<ClientCompany> clients = adminController.listClients();
        System.out.println("\n=== CLIENTS ===");
        clients.forEach(c ->
                System.out.println("ID: " + c.getClientId() + " | " + c.getName() + " | " + c.getEmail()));
    }

    private void listCouriers() {
        List<Courier> couriers = adminController.listCouriers();
        System.out.println("\n=== COURIERS ===");
        couriers.forEach(c ->
                System.out.println("ID: " + c.getCourierId() + " | " + c.getName() + " | " + c.getEmail()));
    }

    private void createTask() {
        System.out.print("Description: ");
        String desc = scanner.nextLine();

        System.out.print("Pickup Location: ");
        String pickup = scanner.nextLine();

        System.out.print("Dropoff Location: ");
        String dropoff = scanner.nextLine();

        System.out.print("Client ID: ");
        int clientId = Integer.parseInt(scanner.nextLine());

        System.out.print("Courier ID: ");
        int courierId = Integer.parseInt(scanner.nextLine());

        ClientCompany client = clientDAO.findById(clientId);
        Courier courier = courierDAO.findById(courierId);

        taskController.createTask(desc, pickup, dropoff, client, courier);

        System.out.println("Task created successfully.");
    }
}