package com.CRUD.VehicleManagement.service.impl;

import com.CRUD.VehicleManagement.model.Vehicle;
import com.CRUD.VehicleManagement.repository.VehicleRepository;
import com.CRUD.VehicleManagement.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VehicleServiceImpl implements VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    // save vehicle in database
    @Override
    public Vehicle saveVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    //get all vehicle form database
    @Override
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    @Override
    public Vehicle getVehicleById(Long id) {
        Optional<Vehicle> employee = vehicleRepository.findById(id);
        if(employee.isPresent()){
            return employee.get();
        }else {
            throw new RuntimeException();
        }
    }

    @Override
    public void deleteVehicle(Long id) {
        //check
        vehicleRepository.findById(id).orElseThrow(RuntimeException::new);
        //delete
        vehicleRepository.deleteById(id);
    }

    @Override
    public List<Vehicle> getVehiclesByServiceYear(String serviceYear) {
        return vehicleRepository.findByServiceYear(serviceYear);
    }

    @Override
    public String getVehicleTypeById(Long id) {
        return vehicleRepository.findVehicleTypeById(id);
    }

    @Override
    public void deleteVehiclesByServiceYear(String serviceYear) {
        vehicleRepository.deleteByServiceYear(serviceYear);
    }


}
