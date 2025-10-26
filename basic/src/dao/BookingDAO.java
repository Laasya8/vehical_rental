package dao;
import java.sql.*;

public class BookingDAO {
    public boolean bookVehicle(int customerId, int vehicleId, String startDate, String endDate) {
        try (Connection conn = DBConnection.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement(
                "INSERT INTO bookings (customer_id, vehicle_id, start_date, end_date) VALUES (?, ?, ?, ?)");
            stmt.setInt(1, customerId);
            stmt.setInt(2, vehicleId);
            stmt.setDate(3, Date.valueOf(startDate));
            stmt.setDate(4, Date.valueOf(endDate));
            int rows = stmt.executeUpdate();

            if (rows > 0) {
                PreparedStatement update = conn.prepareStatement("UPDATE vehicles SET available = false WHERE id = ?");
                update.setInt(1, vehicleId);
                update.executeUpdate();
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
