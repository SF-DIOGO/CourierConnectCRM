package model;

public class Courier {
    private int courierId;
    private String name;
    private String vehicleType;
    private boolean available;
    private double dailyRate;

    public Courier() {}

    public Courier(int courierId, String name, String vehicleType, boolean available, double dailyRate) {
        this.courierId = courierId;
        this.name = name;
        this.vehicleType = vehicleType;
        this.available = available;
        this.dailyRate = dailyRate;
    }

    public Courier(String name, String vehicleType, boolean available, double dailyRate) {
        this.name = name;
        this.vehicleType = vehicleType;
        this.available = available;
        this.dailyRate = dailyRate;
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

    @Override
    public String toString() {
        return "Courier{" +
                "courierId=" + courierId +
                ", name='" + name + '\'' +
                ", vehicleType='" + vehicleType + '\'' +
                ", available=" + available +
                ", dailyRate=" + dailyRate +
                '}';
    }
}