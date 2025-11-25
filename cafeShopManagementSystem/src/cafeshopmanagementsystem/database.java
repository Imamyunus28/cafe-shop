/**
 * Database Connection Manager
 * 
 * This class handles the database connectivity for the Cafe Shop Management System.
 * It provides a centralized way to establish connections to the MySQL database
 * using JDBC.
 * 
 * Database Configuration:
 * - Database Name: cafe
 * - Host: localhost
 * - Port: 3306
 * - Username: root
 * - Password: root
 * 
 * Note: For production deployment, it's recommended to use environment variables
 * or a configuration file for database credentials instead of hardcoding them.
 */
package cafeshopmanagementsystem;

import java.sql.Connection;
import java.sql.DriverManager;

public class database {

    /**
     * Establishes and returns a connection to the MySQL database.
     * 
     * This method:
     * 1. Loads the MySQL JDBC driver
     * 2. Creates a connection to the database using the specified credentials
     * 3. Returns the connection object if successful
     * 
     * @return Connection object if connection is successful, null otherwise
     */
    public static Connection connectDB() {
        try {
            // Load the MySQL JDBC driver
            Class.forName("com.mysql.jdbc.Driver");

            // Establish the database connection
            // Note: SSL is disabled and UTC timezone is set
            Connection connect = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3301/cafe?allowPublicKeyRetrieval=true&useSSL=false",
                    "root",
                "Olamilekan@12"
            );
            return connect;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
