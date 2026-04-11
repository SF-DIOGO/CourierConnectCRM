package com.courierconnect.controller;

import com.courierconnect.dao.AdminControllerDAO;
import com.courierconnect.model.Admin;

public class AdminLoginController {

    private final AdminControllerDAO adminDAO = new AdminControllerDAO();

    public boolean login(String email, String password) {

        Admin admin = adminDAO.findByEmail(email);

        if (admin == null) {
            System.out.println("Admin not found.");
            return false;
        }

        if (!admin.getPassword().equals(password)) {
            System.out.println("Incorrect password.");
            return false;
        }

        return true;
    }
}