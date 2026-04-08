package com.courierconnect.test;

import com.courierconnect.model.Courier;

public class TestCourier {

    public static void main(String[] args) {

        Courier courier = new Courier();
        courier.setName("Diogo");
        courier.setVehicleType("motorbike");
        courier.setAvailable(true);
        courier.setDailyRate(80.0);
        courier.setPhone("987654321");

        System.out.println(courier);
    }
}