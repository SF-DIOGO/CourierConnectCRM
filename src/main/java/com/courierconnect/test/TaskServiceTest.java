package com.courierconnect.test;

import com.courierconnect.model.DeliveryTask;
import com.courierconnect.service.TaskService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TaskServiceTest {

    private final TaskService service = new TaskService();

    @Test
    public void testGetTasksByClient() {
        Assertions.assertNotNull(service.getTasksByClient(1));
    }

    @Test
    public void testGetTasksByCourier() {
        Assertions.assertNotNull(service.getTasksByCourier(1));
    }
}