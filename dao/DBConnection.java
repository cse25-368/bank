//creates connection between local database and program
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**/
public class DBConnection {

    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=acc_db;encrypt=true;trustServerCertificate=true;integratedSecurity=true";
    private static final String USER = "user";
    private static final String PASSWORD = "deathOfM3!";

    public static Connection getConnection() throws SQLException {

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}