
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

}
