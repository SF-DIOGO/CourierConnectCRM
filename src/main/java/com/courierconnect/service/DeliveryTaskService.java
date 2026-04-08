package com.courierconnect.service;

import com.courierconnect.dao.DeliveryTaskDAO;
import com.courierconnect.model.DeliveryTask;

public class DeliveryTaskService {

    private final DeliveryTaskDAO taskDAO = new DeliveryTaskDAO();

    public void createTask(DeliveryTask task) {
        taskDAO.create(task);
    }
}