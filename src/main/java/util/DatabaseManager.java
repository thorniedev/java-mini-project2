package util;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Map;
import java.util.stream.Collectors;

import static util.JdbcConnection.getConnection;

public class DatabaseManager
{
    public static void createTables(String tableName, Map<String, String> columns) {
        // Sanitize Table Name (Basic protection)
        if (!tableName.matches("^[a-zA-Z0-9_]+$")) {
            throw new IllegalArgumentException("Unsafe table name.");
        }

        // Build column string: "id SERIAL PRIMARY KEY, name VARCHAR(255)..."
        String columnDefinition = columns.entrySet().stream()
                .map(entry -> entry.getKey() + " " + entry.getValue())
                .collect(Collectors.joining(", "));

        String sql = String.format("CREATE TABLE IF NOT EXISTS %s (%s);", tableName, columnDefinition);

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Table '" + tableName + "' ready.");
        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        }
    }

    public static void deleteTables(String tableName) {
        String sql = "DROP TABLE IF EXISTS " + tableName + " CASCADE;";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Table '" + tableName + "' deleted successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
