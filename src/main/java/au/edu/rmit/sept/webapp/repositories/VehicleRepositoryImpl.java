package au.edu.rmit.sept.webapp.repositories;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import au.edu.rmit.sept.webapp.models.Vehicle;





@Repository
public class VehicleRepositoryImpl implements VehicleRepository {
    private final DataSource dataSource;

    @Autowired
    public VehicleRepositoryImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    //Get all vehicles in database 
    @Override
    public List<Vehicle> getAllVehicles() { 
        String sql = "SELECT * FROM vehicle";
        List<Vehicle> vehicles = new ArrayList<>();
        try (Connection connection = dataSource.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Vehicle currVehicle = new Vehicle(
                    rs.getInt("id"),
                    rs.getString("make"),
                    rs.getString("model"),
                    rs.getInt("vehicle_year"),
                    rs.getString("description")
                );
                vehicles.add(currVehicle);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error loading vehicles", e);
        }
        return vehicles;
    }

    //Add a vehicle to the database
    @Override
    public void addVehicle(Vehicle vehicle) {
        String sql = "INSERT INTO vehicle (make, model, vehicle_year, description) VALUES (?, ?, ?, ?)";
        try (Connection connection = dataSource.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, vehicle.getMake());
            stmt.setString(2, vehicle.getModel());
            stmt.setInt(3, vehicle.getYear());
            stmt.setString(4, vehicle.getDescription());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error adding vehicle", e);
        }
    }

    //Delete a vehicle from the database
    @Override
    public void deleteVehicle(int id) {
        String sql = "DELETE FROM vehicle WHERE id = ?";
        try (Connection connection = dataSource.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting vehicle", e);
        }
    }

}
