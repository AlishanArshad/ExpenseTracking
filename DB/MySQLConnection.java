import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MySQLConnection {
    public static void main(String[] args) {
        // Database credentials
        String url = "jdbc:mysql://localhost:3306/mydb"; // Replace with your database URL
        String username = "myuser"; // Replace with your username
        String password = "mypassword"; // Replace with your password

        try {
            // Load and register the MySQL driver (optional in modern versions of Java)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish the connection
            Connection conn = DriverManager.getConnection(url, username, password);

            // Print a success message
            System.out.println("Connected to the database!");

            // Close the connection
            conn.close();
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC driver not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Connection failed.");
            e.printStackTrace();
        }
    }
}
