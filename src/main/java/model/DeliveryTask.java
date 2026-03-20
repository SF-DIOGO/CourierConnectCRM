package model;

import java.time.LocalDateTime;

public class DeliveryTask {

    private int taskId;
    private String pickupLocation;
    private String dropoffLocation;
    private String status;
    private LocalDateTime creationDate;
    private LocalDateTime completionDate;
    private int clientId;
    private int courierId;

    public DeliveryTask() {}

    public DeliveryTask(String pickupLocation, String dropoffLocation, String status,
                        LocalDateTime creationDate, LocalDateTime completionDate,
                        int clientId, int courierId) {

        this.pickupLocation = pickupLocation;
        this.dropoffLocation = dropoffLocation;
        this.status = status;
        this.creationDate = creationDate;
        this.completionDate = completionDate;
        this.clientId = clientId;
        this.courierId = courierId;
    }

    // Getters e Setters

    public int getTaskId() { return taskId; }
    public void setTaskId(int taskId) { this.taskId = taskId; }

    public String getPickupLocation() { return pickupLocation; }
    public void setPickupLocation(String pickupLocation) { this.pickupLocation = pickupLocation; }

    public String getDropoffLocation() { return dropoffLocation; }
    public void setDropoffLocation(String dropoffLocation) { this.dropoffLocation = dropoffLocation; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getCreationDate() { return creationDate; }
    public void setCreationDate(LocalDateTime creationDate) { this.creationDate = creationDate; }

    public LocalDateTime getCompletionDate() { return completionDate; }
    public void setCompletionDate(LocalDateTime completionDate) { this.completionDate = completionDate; }

    public int getClientId() { return clientId; }
    public void setClientId(int clientId) { this.clientId = clientId; }

    public int getCourierId() { return courierId; }
    public void setCourierId(int courierId) { this.courierId = courierId; }

    @Override
    public String toString() {
        return "DeliveryTask{" +
                "taskId=" + taskId +
                ", pickupLocation='" + pickupLocation + '\'' +
                ", dropoffLocation='" + dropoffLocation + '\'' +
                ", status='" + status + '\'' +
                ", creationDate=" + creationDate +
                ", completionDate=" + completionDate +
                ", clientId=" + clientId +
                ", courierId=" + courierId +
                '}';
    }
}