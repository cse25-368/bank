
import java.sql.*;

public class TransactionDAO {

// updating balance after withdrawal or deposit transaction
    public boolean updateBalance(String id, double balance) {

        String sql = "UPDATE transaction SET ? WHERE accNo = ?";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, balance);
            ps.setString(2, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public String getTransactionHistory(String id) {
        StringBuilder history = new StringBuilder();
        String sql = "SELECT * FROM transaction WHERE CustomerID = ? ORDER BY date DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String date = rs.getString("date");
                String type = rs.getString("type");
                double amount = rs.getDouble("amount");
                double balance = rs.getDouble("balance");

                history.append(String.format("%s - %s: %.2f, Balance: %.2f%n", date, type, amount, balance));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return history.toString();
    }

}
