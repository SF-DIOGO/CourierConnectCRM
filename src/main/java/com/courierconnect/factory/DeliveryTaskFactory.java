package com.courierconnect.factory;

import com.courierconnect.model.ClientCompany;
import com.courierconnect.model.Courier;
import com.courierconnect.model.DeliveryTask;

public class DeliveryTaskFactory {

    public DeliveryTask createTask(String description, ClientCompany client, Courier courier) {

        DeliveryTask task = new DeliveryTask();

        task.setDescription(description);
        task.setPickupLocation(client.getAddress());   // opcional
        task.setDropoffLocation("Not assigned");       // opcional
        task.setStatus("Pending");
        task.setClientId(client.getClientId());
        task.setCourierId(courier.getCourierId());

        return task;
    }
}