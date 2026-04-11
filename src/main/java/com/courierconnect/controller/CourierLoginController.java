package com.courierconnect.controller;

import com.courierconnect.dao.CourierDAO;
import com.courierconnect.model.Courier;

public class CourierLoginController {

    private final CourierDAO courierDAO = new CourierDAO();

    public Courier login(String email) {
        return courierDAO.findByEmail(email);
    }
}