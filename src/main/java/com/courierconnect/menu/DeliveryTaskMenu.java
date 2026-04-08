package com.courierconnect.menu;

import com.courierconnect.controller.DeliveryTaskController;
import com.courierconnect.dao.ClientCompanyDAO;
import com.courierconnect.dao.CourierDAO;
import com.courierconnect.model.ClientCompany;
import com.courierconnect.model.Courier;

import java.util.Scanner;

public class DeliveryTaskMenu {

    private final Scanner scanner = new Scanner(System.in);
    private final DeliveryTaskController taskController = new DeliveryTaskController();
    private final ClientCompanyDAO clientDAO = new ClientCompanyDAO();
    private final CourierDAO courierDAO = new CourierDAO();

    public void showMenu() {

        System.out.println("=== CREATE DELIVERY TASK ===");

        System.out.print("Description: ");
        String description = scanner.nextLine();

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

        if (client == null) {
            System.out.println("ERROR: Client not found.");
            return;
        }

        if (courier == null) {
            System.out.println("ERROR: Courier not found.");
            return;
        }

        taskController.createTask(description, pickup, dropoff, client, courier);

        System.out.println("Task created successfully.");
    }
}