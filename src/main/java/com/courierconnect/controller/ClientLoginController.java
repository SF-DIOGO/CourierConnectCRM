package com.courierconnect.controller;

import com.courierconnect.dao.ClientCompanyDAO;
import com.courierconnect.model.ClientCompany;

public class ClientLoginController {

    private final ClientCompanyDAO clientDAO = new ClientCompanyDAO();

    public ClientCompany login(String email, String password) {
        ClientCompany client = clientDAO.findByEmail(email);

        if (client == null) return null;
        if (!client.getPassword().equals(password)) return null;

        return client;
    }
}