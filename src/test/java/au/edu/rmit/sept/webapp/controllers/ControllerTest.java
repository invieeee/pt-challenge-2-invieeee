package au.edu.rmit.sept.webapp.controllers;
import au.edu.rmit.sept.webapp.services.VehicleService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.ui.Model;
import static org.mockito.Mockito.verify;
import static org.junit.jupiter.api.Assertions.assertTrue;
import au.edu.rmit.sept.webapp.models.Vehicle;



@ExtendWith(MockitoExtension.class)
public class ControllerTest {
    @Mock
    private VehicleService vehicleService;

    @InjectMocks
    private VehicleController vehicleController;

    @Test
    void testGetAllVehicles() {
        Model model = new ExtendedModelMap();
        vehicleController.getAllVehicles(model);
        verify(vehicleService).getAllVehicles();
        assertTrue(model.containsAttribute("vehicles"));
    }

    @Test 
    void testAddVehicle() {
        Vehicle vehicle = new Vehicle();
        vehicle.setMake("Toyota");
        vehicle.setModel("Camry");
        vehicle.setYear(2020);
        vehicle.setDescription("A reliable sedan");
        String view = vehicleController.addVehicle(vehicle);
        verify(vehicleService).addVehicle(vehicle);
        assertTrue(view.contains("redirect:/"));
    }

    @Test 
    void testDeleteVehicle() {
        Vehicle vehicle = new Vehicle();
        vehicle.setId(1);

        String view = vehicleController.deleteVehicle(vehicle.getId());
        verify(vehicleService).deleteVehicle(vehicle.getId());
        assertTrue(view.contains("redirect:/"));
    }

}
