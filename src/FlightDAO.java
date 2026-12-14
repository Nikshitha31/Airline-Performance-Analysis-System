import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

// DAO = Data Access Object. All SQL queries are kept in this class.
public class FlightDAO {

    // Read every flight from the table
    public ArrayList<Flight> getAllFlights() throws SQLException {
        ArrayList<Flight> flights = new ArrayList<>();
        String sql = "SELECT * FROM flights";

        // try-with-resources closes the connection automatically
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                flights.add(new Flight(
                        rs.getString("flight_no"),
                        rs.getString("airline"),
                        rs.getString("source"),
                        rs.getString("destination"),
                        rs.getDouble("price"),
                        rs.getInt("delay_minutes")));
            }
        }
        return flights;
    }

    // Insert one new flight
    public void addFlight(Flight f) throws SQLException {
        String sql = "INSERT INTO flights VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, f.flightNo);
            ps.setString(2, f.airline);
            ps.setString(3, f.source);
            ps.setString(4, f.destination);
            ps.setDouble(5, f.price);
            ps.setInt(6, f.delayMinutes);
            ps.executeUpdate();
        }
    }
}
