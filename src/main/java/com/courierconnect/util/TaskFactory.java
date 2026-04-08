package com.courierconnect.util;

import com.courierconnect.model.ClientCompany;
import com.courierconnect.model.Courier;
import com.courierconnect.model.DeliveryTask;

public class TaskFactory {

    public DeliveryTask createTask(String description, ClientCompany client, Courier courier) {

        DeliveryTask task = new DeliveryTask();

        task.setDescription(description);
        task.setPickupLocation(client.getAddress());
        task.setDropoffLocation("Not assigned");
        task.setStatus("Pending");
        task.setClientId(client.getClientId());
        task.setCourierId(courier.getCourierId());

        return task;
    }
}