package com.courierconnect.menu;

import com.courierconnect.model.ClientCompany;
import com.courierconnect.model.DeliveryTask;
import com.courierconnect.service.TaskService;
import com.courierconnect.service.PaymentService;
import com.courierconnect.util.Coordinates;
import com.courierconnect.util.PostcodeCoordinates;
import com.courierconnect.util.DistanceCalculator;

import java.util.List;
import java.util.Scanner;

public class ClientMenu {

    private final Scanner scanner = new Scanner(System.in);
    private final TaskService taskService = new TaskService();
    private final PaymentService paymentService = new PaymentService();

    public void showMenu(ClientCompany client) {

        boolean running = true;

        while (running) {
            System.out.println("=== CLIENT MENU ===");
            System.out.println("Welcome, " + client.getName());
            System.out.println("Your Client ID: " + client.getClientId());
            System.out.println();
            System.out.println("1. Request Delivery / Collection");
            System.out.println("2. View My Requested Tasks");
            System.out.println("0. Logout");
            System.out.print("Choose an option: ");

            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    requestTask(client);
                    break;
                case "2":
                    viewRequestedTasks(client);
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void requestTask(ClientCompany client) {

        System.out.println("=== REQUEST NEW TASK ===");

        System.out.print("Pickup Address: ");
        String pickup = scanner.nextLine();

        System.out.print("Dropoff Address: ");
        String dropoff = scanner.nextLine();

        System.out.print("Description: ");
        String description = scanner.nextLine();

        String pickupPostcode = extractPostcode(pickup);
        String dropoffPostcode = extractPostcode(dropoff);

        if (pickupPostcode.isEmpty() || dropoffPostcode.isEmpty()) {
            System.out.println("ERROR: Could not extract postcode from one of the addresses.");
            return;
        }

        Coordinates c1 = PostcodeCoordinates.getCoordinates(pickupPostcode);
        Coordinates c2 = PostcodeCoordinates.getCoordinates(dropoffPostcode);

        if (c1 == null || c2 == null) {
            System.out.println("ERROR: One of the postcodes is not supported by the system.");
            return;
        }

        double distanceMiles = DistanceCalculator.haversine(c1.lat, c1.lon, c2.lat, c2.lon);
        double price = distanceMiles * 3.0;

        System.out.printf("Distance: %.2f miles%n", distanceMiles);
        System.out.printf("Price: £%.2f%n", price);

        // Create task
        DeliveryTask task = new DeliveryTask();
        task.setClientId(client.getClientId());
        task.setPickupLocation(pickup);
        task.setDropoffLocation(dropoff);
        task.setDescription(description);
        task.setStatus("Pending");
        task.setCourierId(null);

        taskService.createTask(task);

        // Create payment (only when courier exists — here it doesn't)
        int paymentId = paymentService.createClientPayment(
                client.getClientId(),
                task.getTaskId(),
                price,
                null // no courier assigned yet
        );

        System.out.println("Task created successfully!");
        System.out.println("Task ID: " + task.getTaskId());
        System.out.println("Payment ID: " + paymentId);
        System.out.println("Payment Status: Pending");
    }

    private void viewRequestedTasks(ClientCompany client) {

        System.out.println("=== MY REQUESTED TASKS ===");

        List<DeliveryTask> tasks = taskService.getTasksByClient(client.getClientId());

        if (tasks.isEmpty()) {
            System.out.println("You have no requested tasks.");
            return;
        }

        for (DeliveryTask t : tasks) {
            System.out.println(t);
        }
    }

    private String extractPostcode(String address) {
        return address.replaceAll("[^A-Za-z0-9]", "").toUpperCase();
    }
}