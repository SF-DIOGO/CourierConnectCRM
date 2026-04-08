package com.courierconnect.menu;

import com.courierconnect.controller.ClientController;
import com.courierconnect.model.ClientCompany;
import com.courierconnect.model.DeliveryTask;

import java.util.List;
import java.util.Scanner;

public class ClientMenu {

    private final Scanner scanner = new Scanner(System.in);
    private final ClientController clientController = new ClientController();

    public void showMenu(ClientCompany client) {
        System.out.println("=== CLIENT MENU ===");
        System.out.println("Welcome, " + client.getName());
        System.out.println("Your Client ID is: " + client.getClientId());
        System.out.println();

        boolean running = true;

        while (running) {
            System.out.println("1. View My Tasks");
            System.out.println("0. Logout");
            System.out.print("Choose an option: ");
            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    viewMyTasks(client);
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void viewMyTasks(ClientCompany client) {
        List<DeliveryTask> tasks = clientController.getTasks(client.getClientId());

        System.out.println("\n=== YOUR TASKS ===");
        if (tasks.isEmpty()) {
            System.out.println("You have no tasks assigned.");
        } else {
            tasks.forEach(System.out::println);
        }
    }
}