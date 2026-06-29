package com.wipro.swcs.entity;

public class Vehicle {

    private String vehicleId;
    private String driverName;
    private String routeName;

    public Vehicle(String vehicleId, String driverName, String routeName) {
        this.vehicleId = vehicleId;
        this.driverName = driverName;
        this.routeName = routeName;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public String getRouteName() {
        return routeName;
    }

    public void setRouteName(String routeName) {
        this.routeName = routeName;
    }

    @Override
    public String toString() {
        return "Vehicle [vehicleId=" + vehicleId +
                ", driverName=" + driverName +
                ", routeName=" + routeName + "]";
    }
}