package au.edu.rmit.sept.webapp.services;
import java.util.List;
import org.springframework.stereotype.Service;
import au.edu.rmit.sept.webapp.models.Vehicle;
import au.edu.rmit.sept.webapp.repositories.VehicleRepository;

@Service
public class VehicleService {
    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.getAllVehicles();
    }
}
