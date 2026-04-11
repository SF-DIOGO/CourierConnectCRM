package com.courierconnect.menu;

import com.courierconnect.model.DeliveryTask;
import com.courierconnect.service.TaskService;

import java.util.List;
import java.util.Scanner;

public class DeliveryTaskMenu {

    private final Scanner scanner = new Scanner(System.in);
    private final TaskService taskService = new TaskService();

    public void showForCourier(int courierId) {
        boolean running = true;

        while (running) {
            System.out.println("=== DELIVERY TASK MENU ===");
            System.out.println("1. View My Tasks");
            System.out.println("2. Mark Task as Completed");
            System.out.println("0. Back");
            System.out.print("Choose an option: ");

            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    viewTasks(courierId);
                    break;
                case "2":
                    completeTask(courierId);
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void viewTasks(int courierId) {
        List<DeliveryTask> tasks = taskService.getTasksByCourier(courierId);

        if (tasks.isEmpty()) {
            System.out.println("You have no tasks.");
            return;
        }

        for (DeliveryTask t : tasks) {
            System.out.println(t);
        }
    }

    private void completeTask(int courierId) {
        System.out.print("Enter Task ID: ");
        int taskId = Integer.parseInt(scanner.nextLine());

        DeliveryTask task = taskService.getTaskById(taskId);
        if (task == null || task.getCourierId() == null || task.getCourierId() != courierId) {
            System.out.println("Task not found or not assigned to you.");
            return;
        }

        taskService.updateStatus(taskId, "Completed");
        System.out.println("Task completed.");
    }
}