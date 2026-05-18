package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;


public class JdbcConnection {

    //    private static final String URL = "jdbc:postgresql://tramway.proxy.rlwy.net:28665/railway";
    //    private static final String USER = "postgres";
    //    private static final String PASSWORD = "awjEsEkHpfeiMkzTXZNIvRQDRwERUBMM";

    private static final String URL = "jdbc:postgresql://localhost:5850/ite-jdbc";
    private static final String USER = "admin";
    private static final String PASSWORD = "admin@123";

    public static Connection getConnection() {
        try {
            return
                    DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            System.err.println(e.getMessage());
            return null;
        }
    }

    public static void createTable(String tableName, String columns) {
        // Use a formatted string to build the query safely
        String sql = String.format("CREATE TABLE IF NOT EXISTS %s (%s);", tableName, columns);

        try (Connection conn = getConnection()) {
            assert conn != null;
            try (Statement stmt = conn.createStatement()) {
                stmt.execute(sql);
                System.out.println("[DB] Table '" + tableName + "' checked/created successfully.");
            }
        } catch (SQLException e) {
            System.err.println("[DB] Error creating table '" + tableName + "': " + e.getMessage());
        }
    }

    // Testing Connection to DB
    static void main(String[] args) {
       try( Connection connection = DriverManager.getConnection(URL, USER, PASSWORD) ){
           if (connection != null){
               System.out.println("Connected to Railway PostgreSQL!!...");
           }
       } catch (SQLException e){
           System.err.format("SQL State: %s\n%s", e.getSQLState(), e.getMessage());
       }
    }

}
