package com.courierconnect.controller;

import com.courierconnect.model.ClientCompany;
import com.courierconnect.model.Courier;
import com.courierconnect.model.DeliveryTask;
import com.courierconnect.service.TaskService;

public class DeliveryTaskController {

    private final TaskService taskService = new TaskService();

    public void createTask(String description,
                           String pickup,
                           String dropoff,
                           ClientCompany client,
                           Courier courier) {

        DeliveryTask task = new DeliveryTask();
        task.setDescription(description);
        task.setPickupLocation(pickup);
        task.setDropoffLocation(dropoff);
        task.setClient(client);
        task.setCourier(courier);
        task.setClientId(client.getClientId());
        task.setCourierId(courier.getCourierId());
        task.setStatus("Pending");

        taskService.addTask(task);
    }
}