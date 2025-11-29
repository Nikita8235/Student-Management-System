import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() {
        Connection conn = null;
        try {
            // JDBC driver load karo
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Database URL, username aur password
            String url = "jdbc:mysql://localhost:3306/studentdb";
            String username = "root";          // apna MySQL username
            String password = "Nikita@12345"; // apna MySQL password

            conn = DriverManager.getConnection(url, username, password);
            System.out.println("✅ Connection Successful!");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ MySQL JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("❌ Connection Failed!");
            e.printStackTrace();
        }
        return conn;
    }

    // Test karne ke liye main method
    public static void main(String[] args) {
        getConnection();
    }
}