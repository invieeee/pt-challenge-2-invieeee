package au.edu.rmit.sept.webapp.repositories;

import java.util.List;

import org.springframework.stereotype.Repository;

import au.edu.rmit.sept.webapp.models.Vehicle;

@Repository
public interface VehicleRepository {
    List<Vehicle> getAllVehicles();
    void addVehicle(Vehicle vehicle);
    void deleteVehicle(int id);
}
