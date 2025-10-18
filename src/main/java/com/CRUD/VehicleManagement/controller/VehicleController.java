package com.CRUD.VehicleManagement.controller;

import com.CRUD.VehicleManagement.model.Vehicle;
import com.CRUD.VehicleManagement.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/vehicles")
@CrossOrigin(origins = "*")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    @PostMapping
    public ResponseEntity<Vehicle> saveVehicle(@RequestBody Vehicle vehicle){
        return new
                ResponseEntity<Vehicle>(vehicleService.saveVehicle(vehicle), HttpStatus.CREATED);
    }

    @GetMapping
    public List<Vehicle> getAllVehicles() {
        return vehicleService.getAllVehicles();
    }

    @GetMapping("/{id}")
    public Vehicle getVehicleById(@PathVariable Long id) {
        return vehicleService.getVehicleById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteVehicle(@PathVariable Long id) {
        vehicleService.deleteVehicle(id);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Vehicle> updateVehicle(@PathVariable Long id, @RequestBody Vehicle vehicleDetails) {
        Vehicle vehicle = vehicleService.getVehicleById(id);

        vehicle.setOwnerName(vehicleDetails.getOwnerName());
        vehicle.setVehicleNumber(vehicleDetails.getVehicleNumber());
        vehicle.setVehicleType(vehicleDetails.getVehicleType());
        vehicle.setServiceYear(vehicleDetails.getServiceYear());

        Vehicle updatedVehicle = vehicleService.saveVehicle(vehicle);
        return new ResponseEntity<>(updatedVehicle, HttpStatus.OK);
    }

    @GetMapping("/year/{serviceYear}")
    public ResponseEntity<List<Vehicle>> getVehiclesByServiceYear(@PathVariable String serviceYear) {
        List<Vehicle> vehicles = vehicleService.getVehiclesByServiceYear(serviceYear);
        return new ResponseEntity<>(vehicles, HttpStatus.OK);
    }

    @GetMapping("/{id}/type")
    public ResponseEntity<String> getVehicleTypeById(@PathVariable Long id) {
        String vehicleType = vehicleService.getVehicleTypeById(id);
        return ResponseEntity.ok(vehicleType);
    }

    @DeleteMapping("/year/{serviceYear}")
    public ResponseEntity<String> deleteVehiclesByYear(@PathVariable String serviceYear) {
        vehicleService.deleteVehiclesByServiceYear(serviceYear);
        return ResponseEntity.ok("All vehicle records for year " + serviceYear + " have been deleted.");
    }


}
