package com.courierconnect.model;

import java.time.LocalDate;

public class Payment {

    private int paymentId;
    private LocalDate weekStart;
    private LocalDate weekEnd;
    private int daysWorked;
    private double amount;
    private int clientId;
    private int courierId;
    private int taskId;
    private String paymentType; // "Client" ou "Courier"
    private LocalDate paymentDate;

    public int getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
    }

    public LocalDate getWeekStart() {
        return weekStart;
    }

    public void setWeekStart(LocalDate weekStart) {
        this.weekStart = weekStart;
    }

    public LocalDate getWeekEnd() {
        return weekEnd;
    }

    public void setWeekEnd(LocalDate weekEnd) {
        this.weekEnd = weekEnd;
    }

    public int getDaysWorked() {
        return daysWorked;
    }

    public void setDaysWorked(int daysWorked) {
        this.daysWorked = daysWorked;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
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

    public int getTaskId() {
        return taskId;
    }

    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    public String getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    @Override
    public String toString() {
        return "Payment{" +
                "paymentId=" + paymentId +
                ", weekStart=" + weekStart +
                ", weekEnd=" + weekEnd +
                ", daysWorked=" + daysWorked +
                ", amount=" + amount +
                ", clientId=" + clientId +
                ", courierId=" + courierId +
                ", taskId=" + taskId +
                ", paymentType='" + paymentType + '\'' +
                ", paymentDate=" + paymentDate +
                '}';
    }
}