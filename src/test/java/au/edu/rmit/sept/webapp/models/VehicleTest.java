package au.edu.rmit.sept.webapp.models;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class VehicleTest {
    @Test
    public void defaultConstructor_shouldCreateDefaultVehicle() {
        Vehicle vehicle = new Vehicle();
        assertEquals(-1, vehicle.getId());
        assertEquals("NONE", vehicle.getMake());
        assertEquals("NONE", vehicle.getModel());
        assertEquals(0, vehicle.getYear());
        assertEquals("NONE", vehicle.getDescription());
    } 

    @Test 
    public void constructor_shouldCreateVehicleWithValues() { 
        Vehicle vehicle = new Vehicle(1, "Toyota", "Camry", 2020, "A reliable sedan");
        assertEquals(1, vehicle.getId());
        assertEquals("Toyota", vehicle.getMake());
        assertEquals("Camry", vehicle.getModel());
        assertEquals(2020, vehicle.getYear());
        assertEquals("A reliable sedan", vehicle.getDescription());
    }

    @Test 
    public void setAndGet_shouldSetandGetValues() { 
        Vehicle vehicle = new Vehicle(); 
        vehicle.setMake("Toyota");
        vehicle.setModel("Camry");
        vehicle.setYear(2020);
        vehicle.setDescription("A reliable sedan");

        assertEquals("Toyota", vehicle.getMake());
        assertEquals("Camry", vehicle.getModel());
        assertEquals(2020, vehicle.getYear());
        assertEquals("A reliable sedan", vehicle.getDescription());
    }
}
