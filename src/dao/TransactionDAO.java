package dao;

import model.Transaction;
import model.Customer;
import model.Product;
import model.Employee;
import config.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class TransactionDAO {
    private Connection connection;
    
    public TransactionDAO() {
        try {
            connection = DBConnection.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(TransactionDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    // Create Transaction
    public int create(Transaction transaction) {
        try {
            String sql = "INSERT INTO transaction (customer_id, product_code, employee_id, total_amount, tax, discount, final_amount, payment_method, quantity, status, loyalty_points_earned) "
                       + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            stmt.setInt(1, transaction.getCustomerId());
            stmt.setString(2, transaction.getProductCode());
            stmt.setString(3, transaction.getEmployeeId());
            stmt.setDouble(4, transaction.getTotalAmount());
            stmt.setDouble(5, transaction.getTax());
            stmt.setDouble(6, transaction.getDiscount());
            stmt.setDouble(7, transaction.getFinalAmount());
            stmt.setString(8, transaction.getPaymentMethod());
            stmt.setInt(9, transaction.getQuantity());
            stmt.setString(10, transaction.getStatus());
            stmt.setInt(11, transaction.getLoyaltyPointsEarned());
            
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        return generatedKeys.getInt(1);
                    }
                }
            }
            return 0;
        } catch (SQLException e) {
            Logger.getLogger(TransactionDAO.class.getName()).log(Level.SEVERE, null, e);
            return 0;
        }
    }
    
    // Get Transactions with Pagination
    public List<Transaction> getTransactionWithPagination(int limit, int offset) throws SQLException {
        List<Transaction> list = new ArrayList<>();
        String sql = "SELECT t.*, c.customerId, c.name as customerName, c.membershipId, c.membershipLevel, "
                   + "p.productName as productName, p.price, p.category, "
                   + "e.employeeId as employeeId, e.name as employee_name, e.position "
                   + "FROM transaction t "
                   + "JOIN customer c ON t.customer_id = c.customerId "
                   + "JOIN product p ON t.product_code = p.productCode "
                   + "JOIN employee e ON t.employee_id = e.employeeId "
                   + "ORDER BY t.id DESC "
                   + "LIMIT ? OFFSET ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, limit);
            stmt.setInt(2, offset);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    list.add(mapResultSetToTransaction(rs));
                }
            }
        }
        return list;
    }
    
    // Get All Transactions
    public List<Transaction> getAllTransactions() {
        List<Transaction> list = new ArrayList<>();
        String sql = "SELECT t.*, c.customerId, c.name as customerName, c.membershipId, c.membershipLevel, "
                   + "p.productName as productName, p.price, p.category, "
                   + "e.employeeId as employeeId, e.name as employee_name, e.position "
                   + "FROM transaction t "
                   + "JOIN customer c ON t.customer_id = c.customerId "
                   + "JOIN product p ON t.product_code = p.productCode "
                   + "JOIN employee e ON t.employee_id = e.employeeId "
                   + "ORDER BY t.id DESC";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                list.add(mapResultSetToTransaction(rs));
            }
        } catch (SQLException e) {
            Logger.getLogger(TransactionDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        return list;
    }
    
    // Get Transaction By ID
    public Transaction getTransactionById(int id) {
        String sql = "SELECT t.*, c.customerId, c.name as customerName, c.membershipId, c.membershipLevel, "
                   + "p.productName as productName, p.price, p.category, "
                   + "e.employeeId as employeeId, e.name as employee_name, e.position "
                   + "FROM transaction t "
                   + "JOIN customer c ON t.customer_id = c.customerId "
                   + "JOIN product p ON t.product_code = p.productCode "
                   + "JOIN employee e ON t.employee_id = e.employeeId "
                   + "WHERE t.id = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToTransaction(rs);
                }
            }
        } catch (SQLException e) {
            Logger.getLogger(TransactionDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }
    
    // Get Transactions By Customer ID
    public List<Transaction> getTransactionByCustomerId(int customerId) {
        List<Transaction> list = new ArrayList<>();
        String sql = "SELECT t.*, c.customerId, c.name as customerName, c.membershipId, c.membershipLevel, "
                   + "p.productName as productName, p.price, p.category, "
                   + "e.employeeId as employeeId, e.name as employee_name, e.position "
                   + "FROM transaction t "
                   + "JOIN customer c ON t.customer_id = c.customerId "
                   + "JOIN product p ON t.product_code = p.productCode "
                   + "JOIN employee e ON t.employee_id = e.employeeId "
                   + "WHERE t.customer_id = ? "
                   + "ORDER BY t.id DESC";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, customerId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    list.add(mapResultSetToTransaction(rs));
                }
            }
        } catch (SQLException e) {
            Logger.getLogger(TransactionDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        return list;
    }
    
    // Search Transactions
    public List<Transaction> searchTransaction(String keyword) {
        List<Transaction> list = new ArrayList<>();
        try {
            String sql = "SELECT t.*, c.customerId, c.name as customerName, c.membershipId, c.membershipLevel, "
                   + "p.productName as productName, p.price, p.category, "
                   + "e.employeeId as employeeId, e.name as employee_name, e.position "
                   + "FROM transaction t "
                   + "JOIN customer c ON t.customer_id = c.customerId "
                   + "JOIN product p ON t.product_code = p.productCode "
                   + "JOIN employee e ON t.employee_id = e.employeeId "
                   + "WHERE c.name LIKE ? "        // search by customer name
                   + "OR c.membershipId LIKE ? "   // search by membership ID
                   + "OR p.productName LIKE ? "    // search by product name
                   + "OR e.name LIKE ? "           // search by employee name
                   + "ORDER BY t.id DESC";

            PreparedStatement stmt = connection.prepareStatement(sql);
            String searchPattern = "%" + keyword + "%";
            stmt.setString(1, searchPattern);
            stmt.setString(2, searchPattern);
            stmt.setString(3, searchPattern);
            stmt.setString(4, searchPattern);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    list.add(mapResultSetToTransaction(rs));
                }
            }
        } catch (SQLException e) {
            Logger.getLogger(TransactionDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        return list;
    }
    
    // Update Transaction
    public int update(Transaction transaction) {
        try {
            String sql = "UPDATE transaction SET customer_id=?, product_code=?, employee_id=?, "
                       + "total_amount=?, tax=?, discount=?, final_amount=?, payment_method=?, "
                       + "quantity=?, status=?, loyalty_points_earned=? WHERE id=?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, transaction.getCustomerId());
            stmt.setString(2, transaction.getProductCode());
            stmt.setString(3, transaction.getEmployeeId());
            stmt.setDouble(4, transaction.getTotalAmount());
            stmt.setDouble(5, transaction.getTax());
            stmt.setDouble(6, transaction.getDiscount());
            stmt.setDouble(7, transaction.getFinalAmount());
            stmt.setString(8, transaction.getPaymentMethod());
            stmt.setInt(9, transaction.getQuantity());
            stmt.setString(10, transaction.getStatus());
            stmt.setInt(11, transaction.getLoyaltyPointsEarned());
            stmt.setInt(12, transaction.getId());
            
            return stmt.executeUpdate();
        } catch (SQLException e) {
            Logger.getLogger(TransactionDAO.class.getName()).log(Level.SEVERE, null, e);
            return 0;
        }
    }
    
    // Delete Transaction
    public int delete(int id) {
        try {
            String sql = "DELETE FROM transaction WHERE id=?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, id);
            return stmt.executeUpdate();
        } catch (SQLException e) {
            Logger.getLogger(TransactionDAO.class.getName()).log(Level.SEVERE, null, e);
            return 0;
        }
    }
    
    // Get Total Transaction Count
    public int getTotalTransactionCount() {
        String sql = "SELECT COUNT(*) FROM transaction";
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            Logger.getLogger(TransactionDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        return 0;
    }
    
    // Get Total Sales by Date
    public double getTotalSalesByDate(String date) {
        String sql = "SELECT SUM(final_amount) FROM transaction WHERE DATE(created_at) = ? AND status = 'Completed'";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, date);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble(1);
                }
            }
        } catch (SQLException e) {
            Logger.getLogger(TransactionDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        return 0;
    }
    
    // Get Total Sales by Month
    public double getTotalSalesByMonth(int month, int year) {
        String sql = "SELECT SUM(final_amount) FROM transaction WHERE MONTH(created_at) = ? AND YEAR(created_at) = ? AND status = 'Completed'";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, month);
            stmt.setInt(2, year);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble(1);
                }
            }
        } catch (SQLException e) {
            Logger.getLogger(TransactionDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        return 0;
    }
    
    // Check if Transaction Exists (for duplicate prevention)
    public boolean isTransactionExists(int customerId, String productCode, int quantity) {
        String sql = "SELECT COUNT(*) FROM transaction WHERE customer_id = ? AND product_code = ? AND quantity = ? AND DATE(created_at) = CURDATE()";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, customerId);
            stmt.setString(2, productCode);
            stmt.setInt(3, quantity);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            Logger.getLogger(TransactionDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        return false;
    }
    
    // Map ResultSet to Transaction
    private Transaction mapResultSetToTransaction(ResultSet rs) throws SQLException {
        Transaction transaction = new Transaction();
        transaction.setId(rs.getInt("id"));
        transaction.setCustomerId(rs.getInt("customer_id"));
        transaction.setProductCode(rs.getString("product_code"));
        transaction.setEmployeeId(rs.getString("employee_id"));
        transaction.setTotalAmount(rs.getDouble("total_amount"));
        transaction.setTax(rs.getDouble("tax"));
        transaction.setDiscount(rs.getDouble("discount"));
        transaction.setFinalAmount(rs.getDouble("final_amount"));
        transaction.setPaymentMethod(rs.getString("payment_method"));
        transaction.setQuantity(rs.getInt("quantity"));
        transaction.setStatus(rs.getString("status"));
        transaction.setLoyaltyPointsEarned(rs.getInt("loyalty_points_earned"));
        transaction.setCreatedAt(rs.getTimestamp("created_at"));
        transaction.setUpdatedAt(rs.getTimestamp("updated_at"));
        
        // Set Customer
        Customer customer = new Customer();
        customer.setCustomerId(rs.getInt("customer_id"));
        customer.setName(rs.getString("customerName"));
        customer.setMembershipId(rs.getString("membershipId"));
        customer.setMembershipLevel(rs.getString("membershipLevel"));
        transaction.setCustomer(customer);
        
        // Set Product
        Product product = new Product();
        product.setProductCode(rs.getString("product_code"));
        product.setProductName(rs.getString("productName"));
        product.setPrice(rs.getDouble("price"));
        product.setCategory(rs.getString("category"));
        transaction.setProduct(product);
        
        // Set Employee
        Employee employee = new Employee();
        employee.setEmployeeId(rs.getString("employee_id"));
        employee.setName(rs.getString("employee_name"));
        employee.setPosition(rs.getString("position"));
        transaction.setEmployee(employee);
        
        return transaction;
    }
}