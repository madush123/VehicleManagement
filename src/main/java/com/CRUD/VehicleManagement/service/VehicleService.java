package com.CRUD.VehicleManagement.service;

import com.CRUD.VehicleManagement.model.Vehicle;

import java.util.List;

public interface VehicleService {
    Vehicle saveVehicle(Vehicle vehicle);
    List<Vehicle> getAllVehicles();
    Vehicle getVehicleById(Long id);
    void deleteVehicle(Long id);
    List<Vehicle> getVehiclesByServiceYear(String serviceYear);
    String getVehicleTypeById(Long id);
    void deleteVehiclesByServiceYear(String serviceYear);
}
