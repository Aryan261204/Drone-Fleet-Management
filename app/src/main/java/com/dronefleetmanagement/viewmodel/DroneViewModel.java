package com.dronefleetmanagement.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.dronefleetmanagement.data.model.Drone;
import com.dronefleetmanagement.data.repository.DroneRepository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class DroneViewModel extends ViewModel {

    private final MutableLiveData<List<Drone>> droneList = new MutableLiveData<>();

    private final DroneRepository repository = new DroneRepository();

    // Master list
    private final List<Drone> allDrones;

    public DroneViewModel() {

        allDrones = repository.getDroneList();

        droneList.setValue(new ArrayList<>(allDrones));
    }

    public LiveData<List<Drone>> getDroneList() {
        return droneList;
    }

    // Search by ID, Name, Location
    public void searchDrone(String query) {

        if (query == null || query.trim().isEmpty()) {

            droneList.setValue(new ArrayList<>(allDrones));
            return;
        }

        String searchText = query.trim().toLowerCase(Locale.ROOT);

        List<Drone> filteredList = allDrones.stream()
                .filter(drone ->
                        drone.getDroneId().toLowerCase(Locale.ROOT).contains(searchText)
                                || drone.getDroneName().toLowerCase(Locale.ROOT).contains(searchText)
                                || drone.getLocation().toLowerCase(Locale.ROOT).contains(searchText))
                .collect(Collectors.toList());

        droneList.setValue(filteredList);
    }

    // Filter by Status
    public void filterStatus(String status) {

        if (status.equalsIgnoreCase("All")) {

            droneList.setValue(new ArrayList<>(allDrones));
            return;
        }

        List<Drone> filtered = allDrones.stream()
                .filter(drone ->
                        drone.getStatus().equalsIgnoreCase(status))
                .collect(Collectors.toList());

        droneList.setValue(filtered);
    }

    // Sort Battery High to Low
    public void sortHighToLow() {

        List<Drone> sortedList = new ArrayList<>(allDrones);

        sortedList.sort((a, b) ->
                Integer.compare(b.getBattery(), a.getBattery()));

        droneList.setValue(sortedList);
    }

    // Sort Battery Low to High
    public void sortLowToHigh() {

        List<Drone> sortedList = new ArrayList<>(allDrones);

        sortedList.sort(Comparator.comparingInt(Drone::getBattery));

        droneList.setValue(sortedList);
    }
}