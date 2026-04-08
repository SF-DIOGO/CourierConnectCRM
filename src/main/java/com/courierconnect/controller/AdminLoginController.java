package com.courierconnect.controller;

import com.courierconnect.dao.AdminControllerDAO;
import com.courierconnect.model.Admin;

public class AdminLoginController {

    private AdminControllerDAO adminDAO = new AdminControllerDAO();

    public boolean login(String username, String password) {
        Admin admin = adminDAO.findByUsername(username);

        if (admin == null) {
            return false; // user not found
        }

        return admin.getPassword().equals(password);
    }
}