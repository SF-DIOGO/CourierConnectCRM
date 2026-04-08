package com.courierconnect.controller;

import com.courierconnect.dao.ClientCompanyDAO;
import com.courierconnect.model.ClientCompany;
import com.courierconnect.model.DeliveryTask;
import com.courierconnect.service.TaskService;

import java.util.List;

public class ClientController {

    private final ClientCompanyDAO clientDAO = new ClientCompanyDAO();
    private final TaskService taskService = new TaskService();

    public ClientCompany findByEmail(String email) {
        return clientDAO.findByEmail(email);
    }

    public List<DeliveryTask> getTasks(int clientId) {
        return taskService.getTasksByClient(clientId);
    }
}