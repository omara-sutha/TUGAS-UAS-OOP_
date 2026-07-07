package controller;

import java.util.List;
import model.Product;
import dao.ProductDAO;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ProductController {
    private ProductDAO productDAO = new ProductDAO();
    
    public String saveProduct(String productCode, String productName, String category, 
                              double price, int stock, String size, String description, 
                              String oldProductCode) {
        try {
            // VALIDASI 
            StringBuilder errors = new StringBuilder();
            
            if (productCode == null || productCode.trim().isEmpty()) {
                errors.append("- Kode produk harus diisi\n");
            } else if (!productCode.matches("^[A-Z0-9]+$")) {
                errors.append("- Kode produk hanya boleh huruf kapital dan angka\n");
            }
            if (productName == null || productName.trim().isEmpty()) {
                errors.append("- Nama produk harus diisi\n");
            }
            if (category == null || category.trim().isEmpty()) {
                errors.append("- Kategori harus dipilih\n");
            }
            if (price <= 0) {
                errors.append("- Harga harus lebih dari 0\n");
            }
            if (stock < 0) {
                errors.append("- Stok tidak boleh negatif\n");
            }
            
            if (errors.length() > 0) {
                return "ERROR: " + errors.toString();
            }
            
            // MEMBUAT OBJEK PRODUCT DI CONTROLLER
            Product product = new Product(productCode.trim(), productName.trim(), 
                                         category.trim(), price, stock, 
                                         size != null ? size.trim() : "Regular",
                                         description != null ? description.trim() : "");
            
            int result;
            if (oldProductCode != null && !oldProductCode.isEmpty()) {
                // UPDATE
                result = productDAO.update(product, oldProductCode);
                return result > 0 ? "SUKSES: Data produk berhasil diperbarui!" 
                                 : "ERROR: Gagal memperbarui data produk";
            } else {
                // CREATE
                result = productDAO.create(product);
                return result > 0 ? "SUKSES: Produk berhasil ditambahkan!" 
                                 : "ERROR: Gagal menambahkan produk baru";
            }
            
        } catch (Exception e) {
            Logger.getLogger(ProductController.class.getName())
                .log(Level.SEVERE, "Error saving product", e);
            return "ERROR: Terjadi kesalahan sistem: " + e.getMessage();
        }
    }
    
    public String deleteProduct(String productCode) {
        try {
            if (productCode == null || productCode.trim().isEmpty()) {
                return "ERROR: Kode produk tidak valid";
            }
            
            int result = productDAO.delete(productCode.trim());
            return result > 0 ? "SUKSES: Produk berhasil dihapus!" 
                             : "ERROR: Gagal menghapus produk";
            
        } catch (Exception e) {
            Logger.getLogger(ProductController.class.getName())
                .log(Level.SEVERE, "Error deleting product", e);
            return "ERROR: Terjadi kesalahan sistem: " + e.getMessage();
        }
    }
    
    // PAGINATION
    public List<Product> getProductPage(int page, int limit) {
        if (page < 1) page = 1;
        if (limit < 1) limit = 5;
        
        int offset = (page - 1) * limit;
        return productDAO.getProductWithPagination(limit, offset);
    }
    
    public int getTotalPages(int limit) {
        if (limit < 1) limit = 5;
        
        int totalRecords = productDAO.getTotalProductCount();
        return (int) Math.ceil((double) totalRecords / limit);
    }
    
    public List<Product> getAllProducts() {
        return productDAO.getProduct();
    }
    
    public List<Product> searchProduct(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllProducts();
        }
        return productDAO.searchProduct(keyword.trim());
    }
    
    public Product getProductByCode(String productCode) {
        if (productCode == null || productCode.trim().isEmpty()) {
            return null;
        }
        return productDAO.getProductByCode(productCode.trim());
    }
    
    public String updateStock(String productCode, int quantity, boolean isAdd) {
        try {
            if (productCode == null || productCode.trim().isEmpty()) {
                return "ERROR: Kode produk tidak valid";
            }
            if (quantity <= 0) {
                return "ERROR: Jumlah harus lebih dari 0";
            }
            
            Product product = productDAO.getProductByCode(productCode.trim());
            if (product == null) {
                return "ERROR: Produk tidak ditemukan";
            }
            
            if (isAdd) {
                product.addStock(quantity);
            } else {
                if (!product.isAvailable(quantity)) {
                    return "ERROR: Stok tidak mencukupi";
                }
                product.reduceStock(quantity);
            }
            
            int result = productDAO.update(product, productCode.trim());
            return result > 0 ? "SUKSES: Stok berhasil diperbarui!" 
                             : "ERROR: Gagal memperbarui stok";
            
        } catch (Exception e) {
            Logger.getLogger(ProductController.class.getName())
                .log(Level.SEVERE, "Error updating stock", e);
            return "ERROR: Terjadi kesalahan sistem: " + e.getMessage();
        }
    }
    
    public List<Product> getProductsByCategory(String category) {
        if (category == null || category.trim().isEmpty()) {
            return List.of();
        }
        return productDAO.getProductsByCategory(category.trim());
    }
}