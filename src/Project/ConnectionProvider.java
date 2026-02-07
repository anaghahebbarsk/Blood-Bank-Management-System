package Project;
import java.sql.*;

public class ConnectionProvider {

    public static Connection getCon() {
        try {
            // ✅ Correct driver for new connector
            Class.forName("com.mysql.cj.jdbc.Driver");

            // ✅ Correct connection string
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bbms?useSSL=false&serverTimezone=UTC",
                "root",
                "Anagha@2628"
            );

            return con;
        } catch (Exception e) {
            e.printStackTrace(); // This will show errors in console if any
            return null;
        }
    }
}
