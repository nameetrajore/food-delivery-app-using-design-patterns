package com.fooddelivery.database;

public class DatabaseConnection {

    private static DatabaseConnection databaseConnection;
    private boolean isConnected;

    private DatabaseConnection() {
        this.isConnected = true;
    }

    public static synchronized DatabaseConnection getInstance() {
        if (databaseConnection == null)
            return databaseConnection = new DatabaseConnection();

        return databaseConnection;
    }

    // Simulate database operations
    public void executeQuery(String query) {
        if (isConnected) {
            System.out.println("Executing: " + query);
        }
    }

    public void disconnect() {
        this.isConnected = false;
        System.out.println("Database disconnected");
    }

    public boolean isConnected() {
        return isConnected;
    }
}
