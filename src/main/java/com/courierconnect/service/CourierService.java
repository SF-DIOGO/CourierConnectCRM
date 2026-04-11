package com.courierconnect.service;

import com.courierconnect.dao.CourierDAO;
import com.courierconnect.model.Courier;

import java.util.List;

public class CourierService {

    private final CourierDAO courierDAO = new CourierDAO();

    public Courier findByEmail(String email) {
        return courierDAO.findByEmail(email);
    }

    public Courier findById(int courierId) {
        return courierDAO.findById(courierId);
    }

    public List<Courier> findAll() {
        return courierDAO.findAll();
    }

    public void incrementWorkDay(int courierId) {
        courierDAO.incrementWorkDay(courierId);
    }

    public void createCourier(Courier courier) {
        courierDAO.create(courier);
    }

    public double calculateWeeklyPayment(int courierId) {
        Courier courier = courierDAO.findById(courierId);

        if (courier == null) {
            return 0;
        }

        return courier.getDailyRate() * courier.getDaysWorked();
    }
}