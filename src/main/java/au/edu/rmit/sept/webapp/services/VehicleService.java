package au.edu.rmit.sept.webapp.services;
import java.util.List;
import au.edu.rmit.sept.webapp.models.Vehicle;
import au.edu.rmit.sept.webapp.repositories.VehicleRepository;
import org.springframework.stereotype.Service;


@Service
public class VehicleService {
    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.getAllVehicles();
    }

    public void addVehicle(Vehicle vehicle) {
        vehicleRepository.addVehicle(vehicle);
    }

    public void deleteVehicle(int id) {
        vehicleRepository.deleteVehicle(id);
    }
}
