package dao;
import model.Vehicle;
import java.sql.*;
import java.util.*;

public class VehicleDAO {
    public List<Vehicle> getAvailableVehicles() {
        List<Vehicle> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM vehicles WHERE available = true");
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                list.add(new Vehicle(
                    rs.getInt("id"),
                    rs.getString("model"),
                    rs.getString("type"),
                    rs.getDouble("price_per_day"),
                    rs.getBoolean("available")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
