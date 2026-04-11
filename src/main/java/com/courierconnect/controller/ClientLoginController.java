package com.courierconnect.controller;

import com.courierconnect.menu.ClientMenu;
import com.courierconnect.model.ClientCompany;
import com.courierconnect.service.ClientCompanyService;

public class ClientLoginController {

    private final ClientCompanyService clientService = new ClientCompanyService();
    private final ClientMenu clientMenu = new ClientMenu();

    public ClientCompany login(String email, String password) {
        ClientCompany client = clientService.findByEmail(email);
        if (client == null) {
            System.out.println("Client not found.");
            return client;
        }

        clientMenu.showMenu(client);
        return client;
    }
}
