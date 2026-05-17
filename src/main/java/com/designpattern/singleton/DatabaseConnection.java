package com.designpattern.singleton;

/**
 * Singleton Pattern: Đảm bảo chỉ có một instance duy nhất của class
 * 
 * Use Case: Kết nối cơ sở dữ liệu, Logger, Configuration Manager
 * Ưu điểm: Kiểm soát toàn cầu, tiết kiệm tài nguyên
 * Nhược điểm: Khó test, có thể gây khó khăn trong đơn vị test
 */
public class DatabaseConnection {
    private static DatabaseConnection instance;
    private String connectionString;
    private boolean isConnected;

    private DatabaseConnection() {
        this.connectionString = "jdbc:mysql://localhost:3306/mydb";
        this.isConnected = false;
    }

    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
            System.out.println("[Singleton] Đã tạo instance DatabaseConnection");
        }
        return instance;
    }

    public void connect() {
        if (!isConnected) {
            System.out.println("[DatabaseConnection] Đang kết nối đến: " + connectionString);
            this.isConnected = true;
            System.out.println("[DatabaseConnection] Kết nối thành công!");
        } else {
            System.out.println("[DatabaseConnection] Đã kết nối rồi!");
        }
    }

    public void disconnect() {
        if (isConnected) {
            System.out.println("[DatabaseConnection] Ngắt kết nối...");
            this.isConnected = false;
        }
    }

    public void executeQuery(String query) {
        if (isConnected) {
            System.out.println("[DatabaseConnection] Thực thi: " + query);
        } else {
            System.out.println("[DatabaseConnection] Lỗi: Chưa kết nối!");
        }
    }

    public String getConnectionString() {
        return connectionString;
    }

    public boolean isConnected() {
        return isConnected;
    }
}
