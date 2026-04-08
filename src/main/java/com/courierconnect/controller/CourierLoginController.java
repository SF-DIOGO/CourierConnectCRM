package com.courierconnect.controller;

import com.courierconnect.dao.CourierDAO;
import com.courierconnect.model.Courier;

public class CourierLoginController {

    private final CourierDAO courierDAO = new CourierDAO();

    public Courier login(String email, String password) {
        Courier courier = courierDAO.findByEmail(email);

        if (courier == null) return null;
        if (!courier.getPassword().equals(password)) return null;

        return courier;
    }
}