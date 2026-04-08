package com.courierconnect.test;

import com.courierconnect.model.Courier;
import com.courierconnect.model.DeliveryTask;

public class TestDeliveryTask {

    public static void main(String[] args) {

        Courier courier = new Courier();
        courier.setName("John Doe");
        courier.setVehicleType("motorbike");
        courier.setAvailable(true);
        courier.setDailyRate(100.0);
        courier.setPhone("123456789");

        DeliveryTask task = new DeliveryTask();
        task.setPickupLocation("Warehouse A");
        task.setDropoffLocation("Client Office");
        task.setDescription("Deliver documents");
        task.setStatus("Pending");
        task.setCourierId(1);
        task.setClientId(1);

        System.out.println(task);
    }
}