package src;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SeatDAO {

    public void getAllSeats() throws SQLException {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM seats")) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String seatNumber = rs.getString("seat_number");
                String status = rs.getString("status");
                System.out.println("ID: " + id + ", Seat: " + seatNumber + ", Status: " + status);
            }
        }
    }

    public void bookSeat(int id) throws SQLException {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement check = conn.prepareStatement("SELECT status FROM seats WHERE id = ?")) {
            check.setInt(1, id);
            ResultSet rs = check.executeQuery();
            if (rs.next()) {
                String status = rs.getString("status");
                if ("AVAILABLE".equalsIgnoreCase(status)) {
                    try (PreparedStatement updatePs = conn.prepareStatement(
                            "UPDATE seats SET status = ? WHERE id = ?")) {
                        updatePs.setString(1, "BOOKED");
                        updatePs.setInt(2, id);
                        updatePs.executeUpdate();
                        System.out.println("Seat with ID " + id + " has been booked successfully.");
                    }
                } else {
                    System.out.println("Seat with ID " + id + " is not available for booking.");
                }
            } else {
                System.out.println("Seat with ID " + id + " does not exist.");
            }
        }
    }

    public void cancelSeat(int id) throws SQLException {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT status FROM seats WHERE id = ?")) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String status = rs.getString("status");
                if ("BOOKED".equalsIgnoreCase(status)) {
                    try (PreparedStatement updatePs = conn.prepareStatement(
                            "UPDATE seats SET status = ? WHERE id = ?")) {
                        updatePs.setString(1, "AVAILABLE");
                        updatePs.setInt(2, id);
                        updatePs.executeUpdate();
                        System.out.println("Seat with ID " + id + " booking has been cancelled successfully.");
                    }
                } else {
                    System.out.println("Seat with ID " + id + " is not booked, cannot cancel.");
                }
            } else {
                System.out.println("Seat with ID " + id + " does not exist.");
            }
        }
    }

    public void bookSeatWithTransaction(int id) throws SQLException {
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(
                    "UPDATE seats SET status=? WHERE id=? AND status=?")) {
                ps.setString(1, "BOOKED");
                ps.setInt(2, id);
                ps.setString(3, "AVAILABLE");
                int rowsAffected = ps.executeUpdate();
                if (rowsAffected > 0) {
                    try (PreparedStatement logPs = conn.prepareStatement(
                            "INSERT INTO bookings (seat_id, booked_at) VALUES (?, NOW())")) {
                        logPs.setInt(1, id);
                        logPs.executeUpdate();
                        conn.commit();
                        System.out.println("Seat with ID " + id + " booked successfully with transaction!");
                    } catch (SQLException e) {
                        conn.rollback();
                        System.out.println("Failed to log booking, rolled back: " + e.getMessage());
                    }
                } else {
                    conn.rollback();
                    System.out.println("Seat with ID " + id + " is not available for booking.");
                }
            }
            catch(SQLException e) {
                conn.rollback();
                System.out.println("Failed to book seat, rolled back: " + e.getMessage());
            }
        }
        catch (SQLException e) {
            System.out.println("Database error && Connection failed: " + e.getMessage());
        }
    }
}