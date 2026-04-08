package com.courierconnect.controller;

import com.courierconnect.dao.CourierDAO;
import com.courierconnect.model.Courier;
import com.courierconnect.model.DeliveryTask;
import com.courierconnect.service.TaskService;

import java.util.List;

public class CourierController {

    private final CourierDAO courierDAO = new CourierDAO();
    private final TaskService taskService = new TaskService();

    public Courier findByEmail(String email) {
        return courierDAO.findByEmail(email);
    }

    public List<DeliveryTask> getTasks(int courierId) {
        return taskService.getTasksByCourier(courierId);
    }

    public void updateTaskStatus(int taskId, String newStatus) {
        taskService.updateStatus(taskId, newStatus);
    }
}