package test;

import dao.DeliveryTaskDAO;
import model.DeliveryTask;

import java.time.LocalDateTime;

public class TestDeliveryTask {

    public static void main(String[] args) {

        DeliveryTaskDAO dao = new DeliveryTaskDAO();

        DeliveryTask task = new DeliveryTask(
                "Warehouse A",
                "Client Office",
                "Pending",
                LocalDateTime.now(),
                null,
                2,   // client_id — exist
                2    // courier_id — Exist
        );

        dao.addTask(task);

        System.out.println("\nListing all tasks:");
        dao.getAllTasks().forEach(System.out::println);
    }
}