package com.learning.patterns.singleton;

/**
 * SINGLETON DESIGN PATTERN
 * 
 * Ensures that a class has only one instance and provides global access to it.
 * This is useful for resources like database connections, loggers, or configuration objects.
 * 
 * This implementation uses:
 * 1. Thread-safe lazy initialization
 * 2. Double-checked locking pattern
 * 3. Volatile keyword to prevent instruction reordering
 */
public class DatabaseConnection {
    
    // Volatile ensures that multiple threads handle the instance variable correctly
    private static volatile DatabaseConnection instance;
    private String connectionString;
    private boolean isConnected;
    
    // Private constructor prevents instantiation from outside
    private DatabaseConnection() {
        // Simulate database connection setup
        this.connectionString = "jdbc:h2:mem:testdb";
        this.isConnected = false;
        System.out.println("🔗 DatabaseConnection instance created!");
    }
    
    /**
     * Thread-safe method to get the singleton instance
     * Uses double-checked locking for performance
     */
    public static DatabaseConnection getInstance() {
        if (instance == null) {
            synchronized (DatabaseConnection.class) {
                if (instance == null) {
                    instance = new DatabaseConnection();
                }
            }
        }
        return instance;
    }
    
    public void connect() {
        if (!isConnected) {
            isConnected = true;
            System.out.println("✅ Connected to database: " + connectionString);
        } else {
            System.out.println("⚠️ Already connected to database");
        }
    }
    
    public void disconnect() {
        if (isConnected) {
            isConnected = false;
            System.out.println("❌ Disconnected from database");
        } else {
            System.out.println("⚠️ Already disconnected from database");
        }
    }
    
    public boolean isConnected() {
        return isConnected;
    }
    
    public String getConnectionString() {
        return connectionString;
    }
    
    public void executeQuery(String query) {
        if (isConnected) {
            System.out.println("🔍 Executing query: " + query);
        } else {
            System.out.println("❌ Cannot execute query - not connected to database");
        }
    }
}
