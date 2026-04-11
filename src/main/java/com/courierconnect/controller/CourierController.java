package com.courierconnect.controller;

import com.courierconnect.model.Courier;
import com.courierconnect.service.CourierService;

import java.util.List;

public class CourierController {

    private final CourierService courierService = new CourierService();

    public Courier findByEmail(String email) {
        return courierService.findByEmail(email);
    }

    public Courier findById(int courierId) {
        return courierService.findById(courierId);
    }

    public List<Courier> findAll() {
        return courierService.findAll();
    }

    public void createCourier(Courier courier) {
        courierService.createCourier(courier);
    }

    public void incrementWorkDay(int courierId) {
        courierService.incrementWorkDay(courierId);
    }
}