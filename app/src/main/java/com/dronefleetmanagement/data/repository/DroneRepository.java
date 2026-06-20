package com.dronefleetmanagement.data.repository;

import com.dronefleetmanagement.data.model.Drone;

import java.util.ArrayList;
import java.util.List;

public class DroneRepository {

    public List<Drone> getDroneList() {

        List<Drone> drones = new ArrayList<>();

        drones.add(
                new Drone(
                        "GA-001",
                        "Survey Drone",
                        85,
                        "Flying",
                        "Mysore",
                        "200m",
                        "50 km/h",
                        "10:30 AM"
                ));

        drones.add(
                new Drone(
                        "GA-002",
                        "Spray Drone",
                        42,
                        "Idle",
                        "Mandya",
                        "150m",
                        "35 km/h",
                        "10:15 AM"
                ));

        drones.add(
                new Drone(
                        "GA-003",
                        "Mapping Drone",
                        18,
                        "Charging",
                        "Bangalore",
                        "120m",
                        "20 km/h",
                        "10:00 AM"
                ));

        drones.add(
                new Drone(
                        "GA-004",
                        "Inspection Drone",
                        67,
                        "Flying",
                        "Tumkur",
                        "180m",
                        "45 km/h",
                        "10:40 AM"
                ));

        drones.add(
                new Drone(
                        "GA-005",
                        "Agriculture Drone",
                        95,
                        "Idle",
                        "Hassan",
                        "220m",
                        "55 km/h",
                        "10:20 AM"
                ));

        return drones;
    }
}