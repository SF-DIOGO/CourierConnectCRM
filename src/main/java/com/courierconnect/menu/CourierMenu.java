package com.courierconnect.menu;

import com.courierconnect.model.Courier;
import com.courierconnect.model.DeliveryTask;
import com.courierconnect.model.Payment;
import com.courierconnect.service.CourierService;
import com.courierconnect.service.TaskService;
import com.courierconnect.service.PaymentService;

import java.util.List;
import java.util.Scanner;

public class CourierMenu {

    private final Scanner scanner = new Scanner(System.in);
    private final TaskService taskService = new TaskService();
    private final PaymentService paymentService = new PaymentService();
    private final CourierService courierService = new CourierService();

    public void showMenu(int courierId) {

        boolean running = true;

        while (running) {
            Courier courier = courierService.findById(courierId);

            System.out.println("=== COURIER MENU ===");
            System.out.println("Courier: " + (courier != null ? courier.getName() : courierId));
            System.out.println("Rate: £" + courier.getDailyRate() + " per day");
            System.out.println();
            System.out.println("1. View Assigned Tasks");
            System.out.println("2. Mark Task as Completed");
            System.out.println("3. View My Payments & Weekly Summary");
            System.out.println("0. Logout");
            System.out.print("Choose an option: ");
            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    viewAssignedTasks(courierId);
                    break;
                case "2":
                    completeTask(courierId);
                    break;
                case "3":
                    viewPaymentsAndSummary(courierId);
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void viewAssignedTasks(int courierId) {
        System.out.println("=== MY ASSIGNED TASKS ===");
        List<DeliveryTask> tasks = taskService.getTasksByCourier(courierId);

        if (tasks.isEmpty()) {
            System.out.println("You have no assigned tasks.");
            return;
        }

        for (DeliveryTask t : tasks) {
            System.out.println(t);
        }
    }

    private void completeTask(int courierId) {
        System.out.print("Enter Task ID to mark as completed: ");
        int taskId = Integer.parseInt(scanner.nextLine());

        DeliveryTask task = taskService.getTaskById(taskId);
        if (task == null || task.getCourierId() == null || task.getCourierId() != courierId) {
            System.out.println("Task not found or not assigned to you.");
            return;
        }

        taskService.updateStatus(taskId, "Completed");
        courierService.incrementWorkDay(courierId);

        System.out.println("Task marked as completed. 1 work day added.");
    }

    private void viewPaymentsAndSummary(int courierId) {
        Courier courier = courierService.findById(courierId);

        System.out.println("=== WEEKLY SUMMARY ===");
        if (courier != null) {
            System.out.println("Work days: " + courier.getDaysWorked());
            System.out.println("Daily rate: £160");
            System.out.println("Weekly amount: £" + (courier.getDaysWorked() * 160));
        } else {
            System.out.println("Courier not found.");
        }
        System.out.println();

        System.out.println("=== PAYMENT HISTORY ===");
        List<Payment> payments = paymentService.findByCourierId(courierId);

        if (payments.isEmpty()) {
            System.out.println("You have no payments yet.");
            return;
        }

        for (Payment p : payments) {
            System.out.println(p);
        }
    }
}