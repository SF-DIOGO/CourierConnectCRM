package com.courierconnect.model;

public class Courier {

    private int courierId;
    private String name;
    private String email;
    private String phone;
    private String vehicleType;
    private int available;
    private double dailyRate;
    private int daysWorked;

    public Courier() {}

    public Courier(String name, String email, String phone, String vehicleType, int available, double dailyRate) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.vehicleType = vehicleType;
        this.available = available;
        this.dailyRate = dailyRate;
        this.daysWorked = 0;
    }

    public Courier(int courierId, String name, String email, String phone, String vehicleType, int available, double dailyRate, int daysWorked) {
        this.courierId = courierId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.vehicleType = vehicleType;
        this.available = available;
        this.dailyRate = dailyRate;
        this.daysWorked = daysWorked;
    }

    public int getCourierId() {
        return courierId;
    }

    public void setCourierId(int courierId) {
        this.courierId = courierId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public int getAvailable() {
        return available;
    }

    public void setAvailable(int available) {
        this.available = available;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public void setDailyRate(double dailyRate) {
        this.dailyRate = dailyRate;
    }

    public int getDaysWorked() {
        return daysWorked;
    }

    public void setDaysWorked(int daysWorked) {
        this.daysWorked = daysWorked;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}