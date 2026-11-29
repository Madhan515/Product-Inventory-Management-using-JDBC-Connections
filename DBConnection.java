package ProductInventoryManagement;


import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        Connection con = null;

        try {
            String url = "jdbc:mysql://localhost:3306/inventory_db";
            String username = "root";
            String password = "MT0322152007";

            con = DriverManager.getConnection(
                url, username, password
            );

        } catch (Exception e) {
            System.out.println("Connection Error: " + e.getMessage());
        }

        return con;
    }
}
