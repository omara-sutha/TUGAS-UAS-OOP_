package dao;

import model.Employee;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import config.DBConnection;

public class EmployeeDAO {
    private Connection connection;

    public EmployeeDAO() {
        try {
            connection = DBConnection.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(EmployeeDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    // Create Employee
    public int create(Employee employee) {
        String sql = "INSERT INTO employee (cardID, employeeId, name, position, salary) VALUES(?,?,?,?,?)";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, employee.getIdCard());
            stmt.setString(2, employee.getEmployeeId());
            stmt.setString(3, employee.getName());
            stmt.setString(4, employee.getPosition());
            stmt.setDouble(5, employee.getSalary());
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0 ? 1 : 0;
            
        } catch (SQLException e) {
            Logger.getLogger(EmployeeDAO.class.getName())
                .log(Level.SEVERE, "Error creating employee", e);
            return 0;
        }
    }

    // Get All Employees
    public List<Employee> getEmployee() {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT * FROM employee ORDER BY name ASC";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                String idCard = rs.getString("cardID");
                String employeeId = rs.getString("employeeId");
                String name = rs.getString("name");
                String position = rs.getString("position");
                double salary = rs.getDouble("salary");
                
                employees.add(new Employee(idCard, name, employeeId, position, salary));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return employees;
    }

    // Get Employees with Pagination
    public List<Employee> getEmployeeWithPagination(int limit, int offset) {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT * FROM employee LIMIT ? OFFSET ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, limit);
            stmt.setInt(2, offset);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String cardID = rs.getString("cardID");
                    String employeeId = rs.getString("employeeId");
                    String name = rs.getString("name");
                    String position = rs.getString("position");
                    double salary = rs.getDouble("salary");
                    
                    employees.add(new Employee(cardID, name, employeeId, position, salary));
                }
            }
        } catch (SQLException e) {
            Logger.getLogger(EmployeeDAO.class.getName())
                .log(Level.SEVERE, "Error getting employees with pagination", e);
        }
        return employees;
    }

    // Get Total Employee Count
    public int getTotalEmployeeCount() {
        String sql = "SELECT COUNT(*) AS total FROM employee";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            if (rs.next()) {
                return rs.getInt("total");
            }
        } catch (SQLException e) {
            Logger.getLogger(EmployeeDAO.class.getName())
                .log(Level.SEVERE, "Error counting employees", e);
        }
        return 0;
    }

    // Search Employees
    public List<Employee> searchEmployee(String keyword) {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT * FROM employee WHERE name LIKE ? OR employeeId LIKE ? OR position LIKE ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            String searchPattern = "%" + keyword + "%";
            stmt.setString(1, searchPattern);
            stmt.setString(2, searchPattern);
            stmt.setString(3, searchPattern);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String cardID = rs.getString("cardID");
                    String employeeId = rs.getString("employeeId");
                    String name = rs.getString("name");
                    String position = rs.getString("position");
                    double salary = rs.getDouble("salary");
                    
                    employees.add(new Employee(cardID, name, employeeId, position, salary));
                }
            }
        } catch (SQLException e) {
            Logger.getLogger(EmployeeDAO.class.getName())
                .log(Level.SEVERE, "Error searching employees", e);
        }
        return employees;
    }

    // Update Employee
    public int update(Employee employee, String employeeId) {
        String sql = "UPDATE employee SET cardID=?, name=?, position=?, salary=? WHERE employeeId=?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, employee.getIdCard());
            stmt.setString(2, employee.getName());
            stmt.setString(3, employee.getPosition());
            stmt.setDouble(4, employee.getSalary());
            stmt.setString(5, employeeId);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0 ? 1 : 0;
            
        } catch (SQLException e) {
            Logger.getLogger(EmployeeDAO.class.getName())
                .log(Level.SEVERE, "Error updating employee", e);
            return 0;
        }
    }

    // Delete Employee
    public int delete(String employeeId) {
        String sql = "DELETE FROM employee WHERE employeeId=?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, employeeId);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0 ? 1 : 0;
            
        } catch (SQLException e) {
            Logger.getLogger(EmployeeDAO.class.getName())
                .log(Level.SEVERE, "Error deleting employee", e);
            return 0;
        }
    }
    
    // Get Employee By ID
    public Employee getEmployeeByEmployeeId(String employeeId) {
        String sql = "SELECT * FROM employee WHERE employeeId = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, employeeId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String idCard = rs.getString("cardID");
                    String name = rs.getString("name");
                    String position = rs.getString("position");
                    double salary = rs.getDouble("salary");
                    
                    return new Employee(idCard, name, employeeId, position, salary);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    // Login - cek username & password
public Employee login(String username, String password) {
    String sql = "SELECT * FROM employee WHERE username = ? AND password = ?";

    try (PreparedStatement stmt = connection.prepareStatement(sql)) {
        stmt.setString(1, username);
        stmt.setString(2, password);

        try (ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                String idCard = rs.getString("cardID");
                String employeeId = rs.getString("employeeId");
                String name = rs.getString("name");
                String position = rs.getString("position");
                double salary = rs.getDouble("salary");

                return new Employee(idCard, name, employeeId, position, salary);
            }
        }
    } catch (SQLException e) {
        Logger.getLogger(EmployeeDAO.class.getName())
            .log(Level.SEVERE, "Error saat login", e);
    }
    return null; // tidak ditemukan / gagal
}
    
    // Get Employees by Position
    public List<Employee> getEmployeesByPosition(String position) {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT * FROM employee WHERE position = ? ORDER BY name ASC";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, position);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String idCard = rs.getString("cardID");
                    String employeeId = rs.getString("employeeId");
                    String name = rs.getString("name");
                    double salary = rs.getDouble("salary");
                    
                    employees.add(new Employee(idCard, name, employeeId, position, salary));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return employees;
    }
}