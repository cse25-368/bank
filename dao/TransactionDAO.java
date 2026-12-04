
import java.sql.*;

public class TransactionDAO {

    // updating balance after withdrawal or deposit transaction and inserting new
    // record in transaction table
    public void newTransaction(String id, double balance, String accType, String label, double amount, String accNo) {

        String updateRecord = "UPDATE account SET balance = ? WHERE customerid = ? AND acctype = ?";
        String insertRecord = "INSERT INTO transactions (type, amount, date, time, accountNo, CustomerID) VALUES (?, ?, CAST(GETDATE() AS DATE), CAST(GETDATE() AS TIME(0)), ?, ?)";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement update = conn.prepareStatement(updateRecord);
                PreparedStatement insert = conn.prepareStatement(insertRecord)) {

            update.setDouble(1, balance);
            update.setString(2, id);
            update.setString(3, accType);

            insert.setString(1, label);
            insert.setDouble(2, amount);
            insert.setString(3, accNo);
            insert.setString(4, id);

            update.executeUpdate();
            insert.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public String getTransactionHistory(String id) {

        StringBuilder history = new StringBuilder();
        String sql = "SELECT acctype, type, amount, date, time FROM transactions JOIN account ON (accountNo = account.accNo)"+
        " WHERE transactions.CustomerID = ? ORDER BY date DESC";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                String acctype = rs.getString("acctype");
                String date = rs.getString("date");
                String type = rs.getString("type");
                double amount = rs.getDouble("amount");

                history.append(String.format("%-10s | %-10s | %-12s | P %8.2f%n", acctype, date, type, amount));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return history.toString();
    }

}
