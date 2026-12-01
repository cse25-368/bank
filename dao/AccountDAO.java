
import java.sql.*;

public class AccountDAO {

    // retrieves account number of a customer
    public String getAccountNo(String id, String type) {
        String sql = "SELECT accno FROM account WHERE customerid = ? AND acctype = ?";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);
            ps.setString(2, type);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String accNo = rs.getString("accno");

                return accNo;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // insertion of new record for an account
    public boolean createAccount(String accNo, String id, String type, String branchName, double balance) {

        String sql = "INSERT INTO account (accno, customerid, acctype, branchname, balance) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, accNo);
            ps.setString(2, id);
            ps.setString(3, type);
            ps.setString(4, branchName);
            ps.setDouble(5, balance);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public double getBalance(String accNo, String type) {
        String sql = "SELECT balance FROM account WHERE accno = ? AND acctype = ?";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, accNo);
            ps.setString(2, type);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble("balance");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0.0;
    }

}