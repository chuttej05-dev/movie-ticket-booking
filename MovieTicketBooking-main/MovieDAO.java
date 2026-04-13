import java.sql.*;

public class MovieDAO {

    public boolean addMovie(String name, String time, int seats) {
        String sql = "INSERT INTO movies(name, time, seats) VALUES (?, ?, ?)";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, time);
            ps.setInt(3, seats);
            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error adding movie: " + e.getMessage());
            return false;
        }
    }

    public boolean bookTicket(int id, int seats) {
        String sql = "UPDATE movies SET seats = seats - ? WHERE id=? AND seats >= ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, seats);
            ps.setInt(2, id);
            ps.setInt(3, seats);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Booking failed: " + e.getMessage());
            return false;
        }
    }
}
