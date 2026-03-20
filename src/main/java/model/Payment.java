package model;

import java.time.LocalDateTime;

public class Payment {
    private int paymentId;
    private int clientId;
    private int taskId;
    private double amount;
    private String paymentType;
    private LocalDateTime paymentDate;

    public Payment() {}

    public Payment(int clientId, int taskId, double amount, String paymentType, LocalDateTime paymentDate) {
        this.clientId = clientId;
        this.taskId = taskId;
        this.amount = amount;
        this.paymentType = paymentType;
        this.paymentDate = paymentDate;
    }

    public Payment(int paymentId, int clientId, int taskId, double amount, String paymentType, LocalDateTime paymentDate) {
        this.paymentId = paymentId;
        this.clientId = clientId;
        this.taskId = taskId;
        this.amount = amount;
        this.paymentType = paymentType;
        this.paymentDate = paymentDate;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
    }

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public int getTaskId() {
        return taskId;
    }

    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDateTime paymentDate) {
        this.paymentDate = paymentDate;
    }

    @Override
    public String toString() {
        return "Payment{" +
                "paymentId=" + paymentId +
                ", clientId=" + clientId +
                ", taskId=" + taskId +
                ", amount=" + amount +
                ", paymentType='" + paymentType + '\'' +
                ", paymentDate=" + paymentDate +
                '}';
    }
}
