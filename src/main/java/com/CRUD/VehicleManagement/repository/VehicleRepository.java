package com.CRUD.VehicleManagement.repository;

import com.CRUD.VehicleManagement.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle,Long> {
    // Find all vehicles by service year
    List<Vehicle> findByServiceYear(String serviceYear);
    String findVehicleTypeById(@Param("id") Long id);

    @Transactional
    void deleteByServiceYear(String serviceYear);
}
