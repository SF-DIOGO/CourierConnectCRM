package com.courierconnect.service;

public class PaymentService {

    private final CourierService courierService = new CourierService();

    public double calculateWeeklyPayment(int courierId) {
        return courierService.calculateWeeklyPayment(courierId);
    }
}