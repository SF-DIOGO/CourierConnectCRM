package com.courierconnect.menu;

import com.courierconnect.model.ClientCompany;
import com.courierconnect.model.Courier;
import com.courierconnect.model.DeliveryTask;
import com.courierconnect.model.Payment;
import com.courierconnect.service.ClientCompanyService;
import com.courierconnect.service.CourierService;
import com.courierconnect.service.TaskService;
import com.courierconnect.service.PaymentService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class AdminMenu {

    private final Scanner scanner = new Scanner(System.in);
    private final TaskService taskService = new TaskService();
    private final PaymentService paymentService = new PaymentService();
    private final CourierService courierService = new CourierService();
    private final ClientCompanyService clientService = new ClientCompanyService();

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public void showMenu() {

        boolean running = true;

        while (running) {
            System.out.println("=== ADMIN MENU ===");
            System.out.println("1. Create Client");
            System.out.println("2. Create Courier");
            System.out.println("3. View Pending Tasks");
            System.out.println("4. Assign Courier to Task");
            System.out.println("5. View Client Payments");
            System.out.println("6. View Courier Payments");
            System.out.println("7. View Courier Work Summary");
            System.out.println("8. Schedule Courier Payment");
            System.out.println("0. Logout");
            System.out.print("Choose an option: ");

            String option = scanner.nextLine();

            switch (option) {
                case "1": createClient(); break;
                case "2": createCourier(); break;
                case "3": viewPendingTasks(); break;
                case "4": assignCourier(); break;
                case "5": viewClientPayments(); break;
                case "6": viewCourierPayments(); break;
                case "7": viewCourierWorkSummary(); break;
                case "8": scheduleCourierPayment(); break;
                case "0": running = false; break;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private void viewPendingTasks() {
        System.out.println("=== PENDING TASKS ===");
        List<DeliveryTask> tasks = taskService.getPendingTasks();

        if (tasks.isEmpty()) {
            System.out.println("No pending tasks.");
            return;
        }

        for (DeliveryTask t : tasks) {
            System.out.println(t);
        }
    }

    private void assignCourier() {
        System.out.print("Enter Task ID to assign: ");
        int taskId = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Courier ID: ");
        int courierId = Integer.parseInt(scanner.nextLine());

        taskService.assignCourier(taskId, courierId);
        System.out.println("Courier assigned successfully.");
    }

    private void viewClientPayments() {
        System.out.println("=== ALL CLIENT PAYMENTS ===");
        List<Payment> payments = paymentService.getAllPayments();

        boolean any = false;
        for (Payment p : payments) {
            if ("CLIENT_PAYMENT".equalsIgnoreCase(p.getPaymentType())) {
                System.out.println(p);
                any = true;
            }
        }

        if (!any) {
            System.out.println("No client payments found.");
        }
    }

    private void viewCourierPayments() {
        System.out.println("=== ALL COURIER PAYMENTS ===");
        List<Payment> payments = paymentService.getAllPayments();

        boolean any = false;
        for (Payment p : payments) {
            if ("COURIER_PAYMENT".equalsIgnoreCase(p.getPaymentType())) {
                System.out.println(p);
                any = true;
            }
        }

        if (!any) {
            System.out.println("No courier payments found.");
        }
    }

    private void viewCourierWorkSummary() {
        System.out.println("=== COURIER WORK SUMMARY ===");

        List<Courier> couriers = courierService.findAll();

        if (couriers.isEmpty()) {
            System.out.println("No couriers found.");
            return;
        }

        for (Courier c : couriers) {
            System.out.println(
                    "Courier ID: " + c.getCourierId() +
                            " | Name: " + c.getName() +
                            " | Work days: " + c.getDaysWorked() +
                            " | Weekly amount: £" + (c.getDaysWorked() * c.getDailyRate())
            );
        }
    }

    private void scheduleCourierPayment() {
        System.out.println("=== SCHEDULE COURIER PAYMENT ===");

        System.out.print("Courier ID: ");
        int courierId = Integer.parseInt(scanner.nextLine());

        System.out.print("Task ID: ");
        int taskId = Integer.parseInt(scanner.nextLine());

        System.out.print("Days worked this week: ");
        int daysWorked = Integer.parseInt(scanner.nextLine());

        System.out.print("Week start date (DD-MM-YYYY): ");
        LocalDate weekStart = LocalDate.parse(scanner.nextLine(), formatter);

        System.out.print("Week end date (DD-MM-YYYY): ");
        LocalDate weekEnd = LocalDate.parse(scanner.nextLine(), formatter);

        double amount = daysWorked * 160.0;

        int paymentId = paymentService.createCourierPayment(
                courierId,
                taskId,
                amount,
                daysWorked,
                weekStart,
                weekEnd
        );

        System.out.println("Courier payment scheduled.");
        System.out.println("Payment ID: " + paymentId);
        System.out.println("Amount: £" + amount);
    }

    private void createClient() {
        System.out.println("=== CREATE CLIENT ===");

        System.out.print("Company Name: ");
        String name = scanner.nextLine();

        System.out.print("Contact Person: ");
        String contactPerson = scanner.nextLine();

        System.out.print("Phone: ");
        String phone = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Address: ");
        String address = scanner.nextLine();

        ClientCompany client = new ClientCompany(name, contactPerson, phone, email, address);

        clientService.create(client);

        System.out.println("Client created successfully.");
    }

    private void createCourier() {
        System.out.println("=== CREATE COURIER ===");

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Phone: ");
        String phone = scanner.nextLine();

        System.out.print("Vehicle Type (Motorbike/Car): ");
        String vehicleType = scanner.nextLine();

        System.out.print("Available (1 = Yes, 0 = No): ");
        int available = Integer.parseInt(scanner.nextLine());

        System.out.print("Daily Rate: ");
        double dailyRate = Double.parseDouble(scanner.nextLine());

        Courier courier = new Courier(name, email, phone, vehicleType, available, dailyRate);

        courierService.createCourier(courier);

        System.out.println("Courier created successfully.");
    }
}