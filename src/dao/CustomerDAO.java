package dao;

import model.Customer;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import config.DBConnection;

public class CustomerDAO {
    private Connection connection;
    
    public CustomerDAO() {
        try {
            connection = DBConnection.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(CustomerDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    // Create Customer
    public int create(Customer customer) {
        try {
            String sql = "INSERT INTO customer (cardID, membershipId, name, membershipLevel, loyaltyPoints) VALUES(?,?,?,?,?)";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, customer.getIdCard());
            stmt.setString(2, customer.getMembershipId());
            stmt.setString(3, customer.getName());
            stmt.setString(4, customer.getMembershipLevel());
            stmt.setInt(5, customer.getLoyaltyPoints());
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0 ? 1 : 0;
            
        } catch (SQLException e) {
            Logger.getLogger(CustomerDAO.class.getName()).log(Level.SEVERE, null, e);
            return 0;
        }
    }
    
    // Get Customers with Pagination
    public List<Customer> getCustomerWithPagination(int limit, int offset) throws SQLException {
        List<Customer> customers = new ArrayList<>();
        String sql = "SELECT * FROM customer LIMIT ? OFFSET ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, limit);
            stmt.setInt(2, offset);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    int customerId = rs.getInt("customerId");
                    String cardID = rs.getString("cardID");
                    String membershipId = rs.getString("membershipId");
                    String name = rs.getString("name");
                    String membershipLevel = rs.getString("membershipLevel");
                    int loyaltyPoints = rs.getInt("loyaltyPoints");
                    
                    Customer customer = new Customer(cardID, name, membershipId, membershipLevel);
                    customer.setCustomerId(customerId);
                    customer.setLoyaltyPoints(loyaltyPoints);
                    
                    customers.add(customer);
                }
            }
        }
        return customers;
    }

    // Get Total Customer Count
    public int getTotalCustomerCount() {
        String sql = "SELECT COUNT(*) FROM customer";
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    // Search Customers
    public List<Customer> searchCustomer(String keyword) {
        List<Customer> customers = new ArrayList<>();
        try {
            String sql = "SELECT * FROM customer WHERE name LIKE ? OR membershipId LIKE ? OR membershipLevel LIKE ?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, "%" + keyword + "%");
            stmt.setString(2, "%" + keyword + "%");
            stmt.setString(3, "%" + keyword + "%");
            
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                int customerId = rs.getInt("customerId");
                String cardID = rs.getString("cardID");
                String membershipId = rs.getString("membershipId");
                String name = rs.getString("name");
                String membershipLevel = rs.getString("membershipLevel");
                int loyaltyPoints = rs.getInt("loyaltyPoints");
                
                Customer customer = new Customer(cardID, name, membershipId, membershipLevel);
                customer.setCustomerId(customerId);
                customer.setLoyaltyPoints(loyaltyPoints);
                
                customers.add(customer);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return customers;
    }
    
    // Update Customer
    public int update(Customer customer, String membershipId) {
        try {
            String sql = "UPDATE customer SET cardID=?, name=?, membershipLevel=?, loyaltyPoints=? WHERE membershipId=?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, customer.getIdCard());
            stmt.setString(2, customer.getName());
            stmt.setString(3, customer.getMembershipLevel());
            stmt.setInt(4, customer.getLoyaltyPoints());
            stmt.setString(5, membershipId);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0 ? 1 : 0;
            
        } catch (SQLException e) {
            Logger.getLogger(CustomerDAO.class.getName()).log(Level.SEVERE, null, e);
            return 0;
        }
    }
    
    // Delete Customer
    public int delete(String membershipId) {
        try {
            String sql = "DELETE FROM customer WHERE membershipId=?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, membershipId);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0 ? 1 : 0;
            
        } catch (SQLException e) {
            Logger.getLogger(CustomerDAO.class.getName()).log(Level.SEVERE, null, e);
            return 0;
        }
    }
    
    // Get All Customers
    public List<Customer> getCustomer() {
        List<Customer> customers = new ArrayList<>();
        String sql = "SELECT * FROM customer ORDER BY name ASC";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                int customerId = rs.getInt("customerId");
                String cardID = rs.getString("cardID");
                String membershipId = rs.getString("membershipId");
                String name = rs.getString("name");
                String membershipLevel = rs.getString("membershipLevel");
                int loyaltyPoints = rs.getInt("loyaltyPoints");
                
                Customer customer = new Customer(cardID, name, membershipId, membershipLevel);
                customer.setCustomerId(customerId);
                customer.setLoyaltyPoints(loyaltyPoints);
                
                customers.add(customer);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return customers;
    }
    
    // Get Customer By ID
    public Customer getCustomerById(int customerId) {
        try {
            String sql = "SELECT * FROM customer WHERE customerId = ?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, customerId);
            
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                String cardID = rs.getString("cardID");
                String membershipId = rs.getString("membershipId");
                String name = rs.getString("name");
                String membershipLevel = rs.getString("membershipLevel");
                int loyaltyPoints = rs.getInt("loyaltyPoints");
                
                Customer customer = new Customer(cardID, name, membershipId, membershipLevel);
                customer.setCustomerId(customerId);
                customer.setLoyaltyPoints(loyaltyPoints);
                return customer;
            }
        } catch (SQLException e) {
            Logger.getLogger(CustomerDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }
    
    // Get Customer By Membership ID
    public Customer getCustomerByMembershipId(String membershipId) {
        try {
            String sql = "SELECT * FROM customer WHERE membershipId = ?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, membershipId);
            
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                int customerId = rs.getInt("customerId");
                String cardID = rs.getString("cardID");
                String name = rs.getString("name");
                String membershipLevel = rs.getString("membershipLevel");
                int loyaltyPoints = rs.getInt("loyaltyPoints");
                
                Customer customer = new Customer(cardID, name, membershipId, membershipLevel);
                customer.setCustomerId(customerId);
                customer.setLoyaltyPoints(loyaltyPoints);
                return customer;
            }
        } catch (SQLException e) {
            Logger.getLogger(CustomerDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }
    
    // Update Loyalty Points
    public int updateLoyaltyPoints(String membershipId, int newPoints) {
        try {
            String sql = "UPDATE customer SET loyaltyPoints = ? WHERE membershipId = ?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, newPoints);
            stmt.setString(2, membershipId);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0 ? 1 : 0;
            
        } catch (SQLException e) {
            Logger.getLogger(CustomerDAO.class.getName()).log(Level.SEVERE, null, e);
            return 0;
        }
    }
}