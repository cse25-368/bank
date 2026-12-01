
import java.sql.*;

public class TransactionDAO {

    // updating balance after withdrawal or deposit transaction
    public boolean updateBalance(String id, double balance, String accType, String label, double amount, String accNo) {

        String update = "UPDATE account SET balance = ? WHERE customerid = ? AND acctype = ?";
        String insert = "INSERT INTO transactions (type, amount, date, time, accNo, CustomerID) VALUES (?, ?, CAST(GETDATE() AS DATE), CAST(GETDATE() AS TIME(0)), ?, ?)";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement up = conn.prepareStatement(update);
                PreparedStatement ins = conn.prepareStatement(insert)) {

            up.setDouble(1, balance);
            up.setString(2, id);
            up.setString(3, accType);

            ins.setString(1, label);
            ins.setDouble(2, amount);
            ins.setString(3, accNo);
            ins.setString(4, id);

            return up.executeUpdate() > 0;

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
