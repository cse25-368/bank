package dao;

import java.sql.*;

public class UserDAO {

    static final String URL = "jdbc:sqlserver://localhost:14333;encrypt=true;trustServerCertificate=true;integratedSecurity=true;";   
   private String currentUser;

       public static Connection getConnection() throws SQLException {       
        return DriverManager.getConnection(URL);   
    }

        public void createAccount(String userName, String userSurname, String userId, String userNumber, String userPassword, String userAddress){
        //data manipulation  
String sql = "INSERT INTO account (name, surname, id, contact, password, address) VALUES (?, ?, ?, ?, ?, ?)";
try (Connection conn = UserDAO.getConnection();
PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
    pstmt.setString(1, userName);
    pstmt.setString(2, userSurname);
    pstmt.setString(3, userId);
    pstmt.setString(4, userNumber);
    pstmt.setString(5, userPassword);
    pstmt.setString(6, userAddress);

    int rowsAffected = pstmt.executeUpdate();
    if (rowsAffected > 0) {
        try (ResultSet keys = pstmt.getGeneratedKeys()) {
            if (keys.next()) {
                int newId = keys.getInt(1);
                System.out.println("Generated ID: " + newId);
            }
        }
    }
} catch (SQLException e)
{ e.printStackTrace();
    }

}

public boolean findUser(String username) {
    String sql = "select accNo from account where accNo = ?";
        try (Connection conn = UserDAO.getConnection();
    PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            try (ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                 String user = rs.getString("accNo");
                   currentUser = user;
                    return true;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
                return false;
        }return false;
    }

 public boolean verifyPassword(String newPassword) {
        
        String sql = "select accNo, password from account where accNo = ?";
        try (Connection conn = UserDAO.getConnection();
PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, currentUser);
        
            try (ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                String userAccNo = rs.getString(1);
                 String password = rs.getString(2);

                   if (userAccNo.equals(currentUser) && newPassword.equals(password)){
                    return true;
                   }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
                
        }return false;
    }

}




     