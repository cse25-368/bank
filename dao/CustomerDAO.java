
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerDAO {

    // registering individual customer type
    public void registerCustomer(String id, String type, String password, String name, String surname, String number,
            String address, String employer) {

        String sql = "INSERT INTO customer (id, customertype, password, firstname, lastname, contact, address, other) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);
            ps.setString(2, type);
            ps.setString(3, password);
            ps.setString(4, name);
            ps.setString(5, surname);
            ps.setString(6, number);
            ps.setString(7, address);
            ps.setString(8, employer);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    // registering organisation customer type
    public void registerCustomer(String id, String type, String password, String name, String number,
            String address, String tradeName) {

        String sql = "INSERT INTO customer (id, customertype, password, firstname, contact, address, other) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);
            ps.setString(2, type);
            ps.setString(3, password);
            ps.setString(4, name);
            ps.setString(5, number);
            ps.setString(6, address);
            ps.setString(7, tradeName);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    // authentication of customer details
    public boolean authenticate(String id, String password) {

        String sql = "SELECT * FROM customer WHERE id=? AND password=?";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // determine if record of customer exists
    public boolean verifyCustomerExistence(String id) {

        String sql = "SELECT id FROM customer WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public String getCustomerNames(String id) {

        String sql = "SELECT firstname, lastname FROM customer WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String first = rs.getString("firstname");
                    String last = rs.getString("lastname");

                    if (last == null) {
                        last = "";
                    }

                    return (first.trim() + " " + last.trim());
                }
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}
