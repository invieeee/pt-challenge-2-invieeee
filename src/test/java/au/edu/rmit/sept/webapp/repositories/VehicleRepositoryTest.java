package au.edu.rmit.sept.webapp.repositories;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.junit.jupiter.api.BeforeEach;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;
import au.edu.rmit.sept.webapp.models.Vehicle;


@SpringBootTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
public class VehicleRepositoryTest {

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired 
    private DataSource dataSource;

    @BeforeEach 
    void setup () throws SQLException { 
        try (Connection connection = dataSource.getConnection()) { 
            Statement stmt = connection.createStatement(); 
            stmt.execute("DROP TABLE IF EXISTS vehicle");
            stmt.execute("CREATE TABLE vehicle  (" + 
                                                "id INT PRIMARY KEY AUTO_INCREMENT, " + 
                                                "make VARCHAR(30), " + 
                                                "model VARCHAR(30), " + 
                                                "vehicle_year INT, " + 
                                                "description VARCHAR(300))");

            
        }
    }

    //checking if getAllVehicles returns empty list when no vehicles in database
    @Test 
    void getAllVehicles_emptyList() { 
        List<Vehicle> vehicles = vehicleRepository.getAllVehicles();
        assertTrue(vehicles.isEmpty());
    }

    //checking if getAllVehicles returns correct list when vehicles in database
    @Test 
    void getAllVehicles_nonEmptyList() throws SQLException { 
        try (Connection connection = dataSource.getConnection()) { 
            Statement stmt = connection.createStatement(); 
            // Inserting two vehicles into the database 
            stmt.execute("INSERT INTO vehicle (make, model, vehicle_year, description) VALUES " + 
                         "('Toyota', 'Camry', 2020, 'A reliable sedan'), " + 
                         "('Honda', 'Civic', 2019, 'A compact car')");
        }

        List<Vehicle> vehicles = vehicleRepository.getAllVehicles();
        assertEquals(2, vehicles.size());

        Vehicle vehicle1 = vehicles.get(0);
        assertEquals("Toyota", vehicle1.getMake());
        assertEquals("Camry", vehicle1.getModel());
        assertEquals(2020, vehicle1.getYear());
        assertEquals("A reliable sedan", vehicle1.getDescription());

        Vehicle vehicle2 = vehicles.get(1);
        assertEquals("Honda", vehicle2.getMake());
        assertEquals("Civic", vehicle2.getModel());
        assertEquals(2019, vehicle2.getYear());
        assertEquals("A compact car", vehicle2.getDescription());
    }

    @Test
    void addVehicle_success() throws SQLException { 
        Vehicle vehicle = new Vehicle();
        vehicle.setMake("Ford");
        vehicle.setModel("Focus");
        vehicle.setYear(2018);
        vehicle.setDescription("A compact car");

        vehicleRepository.addVehicle(vehicle);

        List<Vehicle> vehicles = vehicleRepository.getAllVehicles();
        assertEquals(1, vehicles.size());

        Vehicle retrievedVehicle = vehicles.get(0);
        assertEquals("Ford", retrievedVehicle.getMake());
        assertEquals("Focus", retrievedVehicle.getModel());
        assertEquals(2018, retrievedVehicle.getYear());
        assertEquals("A compact car", retrievedVehicle.getDescription());
    }

    @Test 
    void deleteVehicle_shouldDeleteVehicle() throws SQLException { 
        Vehicle vehicle = new Vehicle();
        vehicle.setMake("Ford");
        vehicle.setModel("Focus");
        vehicle.setYear(2018);
        vehicle.setDescription("A compact car");

        vehicleRepository.addVehicle(vehicle);

        List<Vehicle> vehicles = vehicleRepository.getAllVehicles();
        assertEquals(1, vehicles.size());

        Vehicle retrievedVehicle = vehicles.get(0);
        int vehicleId = retrievedVehicle.getId();

        vehicleRepository.deleteVehicle(vehicleId);

        vehicles = vehicleRepository.getAllVehicles();
        assertTrue(vehicles.isEmpty());
    }
}
