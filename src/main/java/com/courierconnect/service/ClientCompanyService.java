package com.courierconnect.service;

import com.courierconnect.dao.ClientCompanyDAO;
import com.courierconnect.model.ClientCompany;

import java.util.List;

public class ClientCompanyService {

    private final ClientCompanyDAO clientDAO = new ClientCompanyDAO();

    public void create(ClientCompany client) {
        clientDAO.create(client);
    }

    public List<ClientCompany> findAll() {
        return clientDAO.findAll();
    }

    public ClientCompany findById(int id) {
        return clientDAO.findById(id);
    }

    public ClientCompany findByEmail(String email) {
        return clientDAO.findByEmail(email);
    }

    public void update(ClientCompany client) {
        clientDAO.update(client);
    }

    public void delete(int id) {
        clientDAO.delete(id);
    }
}