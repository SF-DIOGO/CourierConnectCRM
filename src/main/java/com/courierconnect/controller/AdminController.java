package com.courierconnect.controller;

import com.courierconnect.model.ClientCompany;
import com.courierconnect.service.ClientCompanyService;

import java.util.List;

public class AdminController {

    private final ClientCompanyService clientCompanyService = new ClientCompanyService();

    public void createClientCompany(String name, String contactPerson, String phone, String email, String address) {
        ClientCompany company = new ClientCompany(name, contactPerson, phone, email, address);
        clientCompanyService.create(company);
    }

    public List<ClientCompany> getAllClients() {
        return clientCompanyService.findAll();
    }

    public ClientCompany getClientById(int clientId) {
        return clientCompanyService.findById(clientId);
    }

    public void updateClientCompany(int clientId, String name, String contactPerson, String phone, String email, String address) {
        ClientCompany company = clientCompanyService.findById(clientId);

        if (company != null) {
            company.setName(name);
            company.setContactPerson(contactPerson);
            company.setPhone(phone);
            company.setEmail(email);
            company.setAddress(address);

            clientCompanyService.update(company);
        }
    }

    public void deleteClientCompany(int clientId) {
        clientCompanyService.delete(clientId);
    }
}