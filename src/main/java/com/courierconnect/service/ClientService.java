package com.courierconnect.service;

import com.courierconnect.dao.ClientCompanyDAO;
import com.courierconnect.model.ClientCompany;

public class ClientService {

    private final ClientCompanyDAO clientDAO = new ClientCompanyDAO();

    public ClientCompany findByEmail(String email) {
        return clientDAO.findByEmail(email);
    }

    public ClientCompany findById(int id) {
        return clientDAO.findById(id);
    }
}