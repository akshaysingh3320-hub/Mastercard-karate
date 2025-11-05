package com.sendbox.Utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Utility class for managing database connections.
 */
public class DbUtility {

    private static Connection connection;

    /**
     * Establishes a database connection using environment-specific properties.
     * @param env Environment name (e.g., "dev", "qa")
     * @return JDBC Connection object
     * @throws SQLException if connection fails
     */
    public static Connection getConnection(String env) throws SQLException {
        // Load environment config
        EnvConfigUtil.loadConfig(env);
        Properties props = EnvConfigUtil.getAllProperties();

        String url = props.getProperty("db.url");
        String user = props.getProperty("db.user");
        String password = props.getProperty("db.password");

        try {
            connection = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to DB: " + url);
        } catch (SQLException e) {
            System.err.println("DB connection failed for env: " + env);
            throw e;
        }

        return connection;
    }

    /**
     * Closes the database connection.
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("DB connection closed.");
            }
        } catch (SQLException e) {
            System.err.println("Error closing DB connection.");
            e.printStackTrace();
        }
    }

    /**
     * Returns the current connection instance.
     * @return Connection object
     */
    public static Connection getCurrentConnection() {
        return connection;
    }
}