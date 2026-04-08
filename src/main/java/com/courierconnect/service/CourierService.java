package com.courierconnect.service;

import com.courierconnect.dao.CourierDAO;
import com.courierconnect.dao.DeliveryTaskDAO;
import com.courierconnect.model.Courier;
import com.courierconnect.model.DeliveryTask;

import java.util.List;

public class CourierService {

    private final CourierDAO courierDAO = new CourierDAO();
    private final DeliveryTaskDAO taskDAO = new DeliveryTaskDAO();

    public Courier findByEmail(String email) {
        return courierDAO.findByEmail(email);
    }

    public Courier findById(int id) {
        return courierDAO.findById(id);
    }

    public List<DeliveryTask> getTasks(int courierId) {
        return taskDAO.findByCourierId(courierId);
    }

    public void updateTaskStatus(int taskId, String newStatus) {
        taskDAO.updateStatus(taskId, newStatus);
    }

    // ⭐ Cálculo do pagamento semanal
    public double calculateWeeklyPayment(int courierId) {
        Courier courier = courierDAO.findById(courierId);
        if (courier == null) return 0;

        List<DeliveryTask> tasks = taskDAO.findByCourierId(courierId);

        long completed = tasks.stream()
                .filter(t -> t.getStatus().equalsIgnoreCase("Completed"))
                .count();

        return completed * courier.getDailyRate();
    }
}