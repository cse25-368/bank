  public class AccountDAO{

public boolean createAccount(String accNo, String id, String type, String branchName, double balance){

String sql = "INSERT INTO account (accno, customerid, acctype, branchname, balance) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1,accNo );
            ps.setString(2, id);
	    ps.setString(3, type);
            ps.setString(4, branchname);
            ps.setString(5, balance);
            
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}