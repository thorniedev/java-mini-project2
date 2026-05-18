package model.dao;

import model.domain.Employee;
import util.JdbcConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EmployeeDao
{
    public void save(Employee employee){

        String sql = """
            INSERT INTO employees (first_name, last_name, salary, hire_date)
            VALUES (?, ?, ?, ?)
        """;

        try (Connection conn = JdbcConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, employee.getFirstName());
            ps.setString(2, employee.getLastName());
            ps.setDouble(3, employee.getSalary());
            ps.setDate(4, Date.valueOf(employee.getHireDate()));

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Failed to save employee: " + e.getMessage());
        }

    }

    public List<Employee> findAll() {
        List<Employee> employees = new ArrayList<>();

        String sql = "SELECT * FROM employees ORDER BY id";

        try (Connection conn = JdbcConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                employees.add(mapResultSetToEmployee(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to find employees: " + e.getMessage());
        }

        return employees;
    }

    public Optional<Employee> findById(Long id) {
        String sql = "SELECT * FROM employees WHERE id = ?";

        try (Connection conn = JdbcConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToEmployee(rs));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to find employee: " + e.getMessage());
        }

        return Optional.empty();
    }

    public void update(Employee employee) {
        String sql = """
            UPDATE employees
            SET first_name = ?, last_name = ?, salary = ?, hire_date = ?
            WHERE id = ?
        """;

        try (Connection conn = JdbcConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, employee.getFirstName());
            ps.setString(2, employee.getLastName());
            ps.setDouble(3, employee.getSalary());
            ps.setDate(4, Date.valueOf(employee.getHireDate()));
            ps.setLong(5, employee.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Failed to update employee: " + e.getMessage());
        }
    }

    public void deleteById(Long id) {
        String sql = "DELETE FROM employees WHERE id = ?";

        try (Connection conn = JdbcConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete employee: " + e.getMessage());
        }
    }

    public boolean existsById(Long id) {
        String sql = "SELECT COUNT(*) FROM employees WHERE id = ?";

        try (Connection conn = JdbcConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to check employee: " + e.getMessage());
        }
    }

    private Employee mapResultSetToEmployee(ResultSet rs) throws SQLException {
        Employee employee = new Employee();

        employee.setId(rs.getLong("id"));
        employee.setFirstName(rs.getString("first_name"));
        employee.setLastName(rs.getString("last_name"));
        employee.setSalary(rs.getDouble("salary"));
        employee.setHireDate(rs.getDate("hire_date").toLocalDate());

        return employee;
    }

}
