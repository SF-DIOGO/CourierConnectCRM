package com.courierconnect.service;

import com.courierconnect.dao.DeliveryTaskDAO;
import com.courierconnect.model.DeliveryTask;

import java.util.List;

public class TaskService {

    private final DeliveryTaskDAO taskDAO = new DeliveryTaskDAO();

    public void addTask(DeliveryTask task) {
        taskDAO.create(task);
    }

    public List<DeliveryTask> getTasksByClient(int clientId) {
        return taskDAO.findByClientId(clientId);
    }

    public List<DeliveryTask> getTasksByCourier(int courierId) {
        return taskDAO.findByCourierId(courierId);
    }

    public void updateStatus(int taskId, String newStatus) {
        taskDAO.updateStatus(taskId, newStatus);
    }
}