package com.courierconnect.model;

public class Courier {

    private int courierId;
    private String name;
    private String vehicleType;
    private boolean available;
    private double dailyRate;
    private String phone;

    private String email;
    private String password;

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    // Empty constructor (required for new Courier())
    public Courier() {}

    // Optional full constructor (use only if quiseres)
    public Courier(String name, String vehicleType, boolean available, double dailyRate, String phone) {
        this.name = name;
        this.vehicleType = vehicleType;
        this.available = available;
        this.dailyRate = dailyRate;
        this.phone = phone;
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

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public void setDailyRate(double dailyRate) {
        this.dailyRate = dailyRate;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return "Courier{" +
                "courierId=" + courierId +
                ", name='" + name + '\'' +
                ", vehicleType='" + vehicleType + '\'' +
                ", available=" + available +
                ", dailyRate=" + dailyRate +
                ", phone='" + phone + '\'' +
                '}';
    }
}