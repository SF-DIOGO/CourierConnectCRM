package com.courierconnect.controller;

import com.courierconnect.dao.ClientCompanyDAO;
import com.courierconnect.dao.CourierDAO;
import com.courierconnect.model.ClientCompany;
import com.courierconnect.model.Courier;

import java.util.List;

public class AdminController {

    private final ClientCompanyDAO clientDAO = new ClientCompanyDAO();
    private final CourierDAO courierDAO = new CourierDAO();

    public ClientCompany createClient(String name, String address, String phone, String email, String password) {
        ClientCompany c = new ClientCompany();
        c.setName(name);
        c.setAddress(address);
        c.setPhone(phone);
        c.setEmail(email);
        c.setPassword(password);

        clientDAO.create(c);

        ClientCompany saved = clientDAO.findByEmail(email);
        System.out.println("Client created with ID: " + saved.getClientId());
        return saved;
    }

    public Courier createCourier(String name, String vehicleType, boolean available,
                                 double dailyRate, String phone, String email, String password) {

        Courier c = new Courier();
        c.setName(name);
        c.setVehicleType(vehicleType);
        c.setAvailable(available);
        c.setDailyRate(dailyRate);
        c.setPhone(phone);
        c.setEmail(email);
        c.setPassword(password);

        courierDAO.create(c);

        Courier saved = courierDAO.findByEmail(email);
        System.out.println("Courier created with ID: " + saved.getCourierId());
        return saved;
    }

    public List<ClientCompany> listClients() {
        return clientDAO.findAll();
    }

    public List<Courier> listCouriers() {
        return courierDAO.findAll();
    }
}