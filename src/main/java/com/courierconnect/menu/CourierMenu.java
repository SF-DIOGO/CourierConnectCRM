package com.courierconnect.menu;

import com.courierconnect.controller.CourierController;
import com.courierconnect.model.Courier;
import com.courierconnect.model.DeliveryTask;

import java.util.List;
import java.util.Scanner;

public class CourierMenu {

    private final Scanner scanner = new Scanner(System.in);
    private final CourierController courierController = new CourierController();

    public void showMenu(Courier courier) {
        System.out.println("=== COURIER MENU ===");
        System.out.println("Welcome, " + courier.getName());
        System.out.println("Your Courier ID is: " + courier.getCourierId());
        System.out.println();

        boolean running = true;

        while (running) {
            System.out.println("1. View My Tasks");
            System.out.println("2. Update Task Status");
            System.out.println("0. Logout");
            System.out.print("Choose an option: ");
            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    viewMyTasks(courier);
                    break;

                case "2":
                    updateTaskStatus();
                    break;

                case "0":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void viewMyTasks(Courier courier) {
        List<DeliveryTask> tasks = courierController.getTasks(courier.getCourierId());

        System.out.println("\n=== YOUR TASKS ===");
        if (tasks.isEmpty()) {
            System.out.println("You have no tasks assigned.");
        } else {
            tasks.forEach(System.out::println);
        }
    }

    private void updateTaskStatus() {
        System.out.print("Enter Task ID: ");
        int taskId = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter new status (Pending / In Progress / Completed): ");
        String status = scanner.nextLine();

        courierController.updateTaskStatus(taskId, status);
        System.out.println("Task updated successfully.");
    }
}