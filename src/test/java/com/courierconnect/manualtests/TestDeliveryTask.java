package com.courierconnect.manualtests;

import com.courierconnect.model.DeliveryTask;

public class TestDeliveryTask {
    public static void main(String[] args) {

        DeliveryTask task = new DeliveryTask();
        task.setTaskId(1);
        task.setClientId(10);
        task.setCourierId(5);
        task.setPickupLocation("Warehouse A, LU7 1RW");
        task.setDropoffLocation("Client Office, HA1 1XH");
        task.setDescription("Deliver documents");
        task.setStatus("Pending");

        System.out.println(task);
    }
}