package com.dronefleetmanagement.data.model;

import java.io.Serializable;

public class Drone implements Serializable {

    private String droneId;
    private String droneName;
    private int battery;
    private String status;
    private String location;
    private String altitude;
    private String speed;
    private String lastUpdated;

    public Drone(String droneId,
                 String droneName,
                 int battery,
                 String status,
                 String location,
                 String altitude,
                 String speed,
                 String lastUpdated) {

        this.droneId = droneId;
        this.droneName = droneName;
        this.battery = battery;
        this.status = status;
        this.location = location;
        this.altitude = altitude;
        this.speed = speed;
        this.lastUpdated = lastUpdated;
    }

    public String getDroneId() {
        return droneId;
    }

    public String getDroneName() {
        return droneName;
    }

    public int getBattery() {
        return battery;
    }

    public String getStatus() {
        return status;
    }

    public String getLocation() {
        return location;
    }

    public String getAltitude() {
        return altitude;
    }

    public String getSpeed() {
        return speed;
    }

    public String getLastUpdated() {
        return lastUpdated;
    }
}