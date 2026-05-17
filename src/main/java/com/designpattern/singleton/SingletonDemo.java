package com.designpattern.singleton;

public class SingletonDemo {
    public static void main(String[] args) {
        System.out.println("=== SINGLETON PATTERN DEMO ===\n");

        DatabaseConnection db1 = DatabaseConnection.getInstance();
        db1.connect();

        DatabaseConnection db2 = DatabaseConnection.getInstance();
        
        System.out.println("\ndb1 == db2: " + (db1 == db2));
        
        System.out.println();
        db2.executeQuery("SELECT * FROM users");

        System.out.println();
        db1.disconnect();
    }
}
