package com.courierconnect.service;

import com.courierconnect.dao.DeliveryTaskDAO;
import com.courierconnect.model.DeliveryTask;

import java.util.List;

public class TaskService {

    private final DeliveryTaskDAO taskDAO = new DeliveryTaskDAO();

    public void createTask(DeliveryTask task) {
        taskDAO.create(task);
    }

    public DeliveryTask getTaskById(int id) {
        return taskDAO.findById(id);
    }

    public List<DeliveryTask> getAllTasks() {
        return taskDAO.findAll();
    }

    public List<DeliveryTask> getPendingTasks() {
        return taskDAO.findPending();
    }

    public List<DeliveryTask> getTasksByClient(int clientId) {
        return taskDAO.findByClientId(clientId);
    }

    public List<DeliveryTask> getTasksByCourier(int courierId) {
        return taskDAO.findByCourierId(courierId);
    }

    public void updateStatus(int taskId, String status) {
        taskDAO.updateStatus(taskId, status);
    }

    public void assignCourier(int taskId, int courierId) {
        taskDAO.assignCourier(taskId, courierId);
    }

    public void completeTask(int taskId, int courierId) {
        taskDAO.updateStatus(taskId, "Completed");

        // Register day work
        CourierService courierService = new CourierService();
        courierService.incrementWorkDay(courierId);
    }
}