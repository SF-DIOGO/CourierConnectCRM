package com.courierconnect.model;

public class DeliveryTask {

    private int taskId;
    private String description;
    private String status;
    private String pickupLocation;
    private String dropoffLocation;
    private int clientId;
    private int courierId;
    private ClientCompany client;
    private Courier courier;

    public DeliveryTask() {
        this.status = "Pending"; // status padrão
    }

    // Getters e Setters
    public int getTaskId() {
        return taskId;
    }

    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public void setPickupLocation(String pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    public String getDropoffLocation() {
        return dropoffLocation;
    }

    public void setDropoffLocation(String dropoffLocation) {
        this.dropoffLocation = dropoffLocation;
    }

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public int getCourierId() {
        return courierId;
    }

    public void setCourierId(int courierId) {
        this.courierId = courierId;
    }

    public ClientCompany getClient() {
        return client;
    }

    public void setClient(ClientCompany client) {
        this.client = client;
    }

    public Courier getCourier() {
        return courier;
    }

    public void setCourier(Courier courier) {
        this.courier = courier;
    }

    @Override
    public String toString() {
        return "Task ID: " + taskId +
                " | Description: " + description +
                " | Pickup: " + pickupLocation +
                " | Dropoff: " + dropoffLocation +
                " | Status: " + status +
                " | Client ID: " + clientId +
                " | Courier ID: " + courierId;
    }
}