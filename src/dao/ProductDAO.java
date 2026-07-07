package dao;

import model.Product;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import config.DBConnection;

public class ProductDAO {
    private Connection connection;

    public ProductDAO() {
        try {
            connection = DBConnection.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(ProductDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    // Create Product
    public int create(Product product) {
        String sql = "INSERT INTO product (productCode, productName, category, price, stock, size, description) VALUES(?,?,?,?,?,?,?)";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, product.getProductCode());
            stmt.setString(2, product.getProductName());
            stmt.setString(3, product.getCategory());
            stmt.setDouble(4, product.getPrice());
            stmt.setInt(5, product.getStock());
            stmt.setString(6, product.getSize());
            stmt.setString(7, product.getDescription());
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0 ? 1 : 0;
            
        } catch (SQLException e) {
            Logger.getLogger(ProductDAO.class.getName())
                .log(Level.SEVERE, "Error creating product", e);
            return 0;
        }
    }

    // Get Products with Pagination
    public List<Product> getProductWithPagination(int limit, int offset) {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM product LIMIT ? OFFSET ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, limit);
            stmt.setInt(2, offset);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String productCode = rs.getString("productCode");
                    String productName = rs.getString("productName");
                    String category = rs.getString("category");
                    double price = rs.getDouble("price");
                    int stock = rs.getInt("stock");
                    String size = rs.getString("size");
                    String description = rs.getString("description");
                    
                    products.add(new Product(productCode, productName, category, price, stock, size, description));
                }
            }
        } catch (SQLException e) {
            Logger.getLogger(ProductDAO.class.getName())
                .log(Level.SEVERE, "Error getting products with pagination", e);
        }
        return products;
    }
    
    // Get Total Product Count
    public int getTotalProductCount() {
        String sql = "SELECT COUNT(*) AS total FROM product";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            if (rs.next()) {
                return rs.getInt("total");
            }
        } catch (SQLException e) {
            Logger.getLogger(ProductDAO.class.getName())
                .log(Level.SEVERE, "Error counting products", e);
        }
        return 0;
    }

    // Search Products
    public List<Product> searchProduct(String keyword) {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM product WHERE productName LIKE ? OR productCode LIKE ? OR category LIKE ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            String searchPattern = "%" + keyword + "%";
            stmt.setString(1, searchPattern);
            stmt.setString(2, searchPattern);
            stmt.setString(3, searchPattern);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String productCode = rs.getString("productCode");
                    String productName = rs.getString("productName");
                    String category = rs.getString("category");
                    double price = rs.getDouble("price");
                    int stock = rs.getInt("stock");
                    String size = rs.getString("size");
                    String description = rs.getString("description");
                    
                    products.add(new Product(productCode, productName, category, price, stock, size, description));
                }
            }
        } catch (SQLException e) {
            Logger.getLogger(ProductDAO.class.getName())
                .log(Level.SEVERE, "Error searching products", e);
        }
        return products;
    }

    // Update Product
    public int update(Product product, String productCode) {
        String sql = "UPDATE product SET productName=?, category=?, price=?, stock=?, size=?, description=? WHERE productCode=?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, product.getProductName());
            stmt.setString(2, product.getCategory());
            stmt.setDouble(3, product.getPrice());
            stmt.setInt(4, product.getStock());
            stmt.setString(5, product.getSize());
            stmt.setString(6, product.getDescription());
            stmt.setString(7, productCode);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0 ? 1 : 0;
            
        } catch (SQLException e) {
            Logger.getLogger(ProductDAO.class.getName())
                .log(Level.SEVERE, "Error updating product", e);
            return 0;
        }
    }

    // Delete Product
    public int delete(String productCode) {
        String sql = "DELETE FROM product WHERE productCode=?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, productCode);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0 ? 1 : 0;
            
        } catch (SQLException e) {
            Logger.getLogger(ProductDAO.class.getName())
                .log(Level.SEVERE, "Error deleting product", e);
            return 0;
        }
    }
    
    // Get All Products
    public List<Product> getProduct() {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM product ORDER BY productName ASC";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                String productCode = rs.getString("productCode");
                String productName = rs.getString("productName");
                String category = rs.getString("category");
                double price = rs.getDouble("price");
                int stock = rs.getInt("stock");
                String size = rs.getString("size");
                String description = rs.getString("description");
                
                products.add(new Product(productCode, productName, category, price, stock, size, description));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return products;
    }

    // Get Product By Code
    public Product getProductByCode(String productCode) {
        String sql = "SELECT * FROM product WHERE productCode = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, productCode);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String productName = rs.getString("productName");
                    String category = rs.getString("category");
                    double price = rs.getDouble("price");
                    int stock = rs.getInt("stock");
                    String size = rs.getString("size");
                    String description = rs.getString("description");
                    
                    return new Product(productCode, productName, category, price, stock, size, description);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    // Get Products by Category
    public List<Product> getProductsByCategory(String category) {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM product WHERE category = ? ORDER BY productName ASC";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, category);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String productCode = rs.getString("productCode");
                    String productName = rs.getString("productName");
                    double price = rs.getDouble("price");
                    int stock = rs.getInt("stock");
                    String size = rs.getString("size");
                    String description = rs.getString("description");
                    
                    products.add(new Product(productCode, productName, category, price, stock, size, description));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return products;
    }
}