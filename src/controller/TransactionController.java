package controller;

import dao.TransactionDAO;
import dao.CustomerDAO;
import dao.ProductDAO;
import dao.EmployeeDAO;
import model.Transaction;
import model.Customer;
import model.Product;
import model.Employee;

import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class TransactionController {
    private TransactionDAO transactionDAO;
    private CustomerDAO customerDAO;
    private ProductDAO productDAO;
    private EmployeeDAO employeeDAO;
    
    public TransactionController() {
        this.transactionDAO = new TransactionDAO();
        this.customerDAO = new CustomerDAO();
        this.productDAO = new ProductDAO();
        this.employeeDAO = new EmployeeDAO();
    }
    
    // Get All Data for Dropdown
    public List<Customer> getAllCustomers() {
        return customerDAO.getCustomer();
    }
    
    public List<Product> getAllProducts() {
        return productDAO.getProduct();
    }
    
    public List<Employee> getAllEmployees() {
        return employeeDAO.getEmployee();
    }
    
    // Save Transaction
    public String saveTransaction(int customerId, String productCode, String employeeId,
                                  int quantity, double totalAmount, String paymentMethod) {
        // Validasi input
        if (customerId <= 0) {
            return "ERROR: ID Pelanggan harus diisi";
        }
        if (productCode == null || productCode.trim().isEmpty()) {
            return "ERROR: Kode produk harus diisi";
        }
        if (employeeId == null || employeeId.trim().isEmpty()) {
            return "ERROR: Employee ID harus diisi";
        }
        if (quantity <= 0) {
            return "ERROR: Jumlah harus lebih dari 0";
        }
        if (totalAmount <= 0) {
            return "ERROR: Total harga harus lebih dari 0";
        }
        if (paymentMethod == null || paymentMethod.trim().isEmpty()) {
            return "ERROR: Metode pembayaran harus dipilih";
        }
        
        // Check Product Stock
        Product product = productDAO.getProductByCode(productCode.trim());
        if (product == null) {
            return "ERROR: Produk tidak ditemukan";
        }
        if (!product.isAvailable(quantity)) {
            return "ERROR: Stok produk tidak mencukupi";
        }
        
        // Check if Customer exists
        Customer customer = customerDAO.getCustomerById(customerId);
        if (customer == null) {
            return "ERROR: Pelanggan tidak ditemukan";
        }
        
        // Check if Employee exists
        Employee employee = employeeDAO.getEmployeeByEmployeeId(employeeId.trim());
        if (employee == null) {
            return "ERROR: Karyawan tidak ditemukan";
        }
        
        // Create Transaction
        Transaction transaction = new Transaction(customerId, productCode.trim(), 
                                                  employeeId.trim(), quantity, totalAmount);
        transaction.setPaymentMethod(paymentMethod.trim());
        transaction.setStatus("Completed");
        
        // Calculate loyalty points (1 point per Rp 10,000)
        int loyaltyPointsEarned = (int) (totalAmount / 10000);
        transaction.setLoyaltyPointsEarned(loyaltyPointsEarned);
        
        // Calculate final amount
        transaction.calculateFinalAmount();
        
        // Save Transaction
        int result = transactionDAO.create(transaction);
        
        if (result > 0) {
            // Update Product Stock
            product.reduceStock(quantity);
            productDAO.update(product, productCode.trim());
            
            // Update Customer Loyalty Points
            customer.addLoyaltyPoints(loyaltyPointsEarned);
            customerDAO.updateLoyaltyPoints(customer.getMembershipId(), customer.getLoyaltyPoints());
            
            return "SUKSES: Transaksi berhasil disimpan dengan ID " + result + 
                   "\nLoyalty Points earned: " + loyaltyPointsEarned;
        } else {
            return "ERROR: Gagal menyimpan transaksi";
        }
    }
    
    // Update Transaction
    public String updateTransaction(int id, int customerId, String productCode, String employeeId,
                                   int quantity, double totalAmount, String paymentMethod, 
                                   String status, int loyaltyPointsEarned) {
        // Validasi input
        if (id <= 0) {
            return "ERROR: ID Transaksi tidak valid";
        }
        if (customerId <= 0) {
            return "ERROR: ID Pelanggan harus diisi";
        }
        if (productCode == null || productCode.trim().isEmpty()) {
            return "ERROR: Kode produk harus diisi";
        }
        if (employeeId == null || employeeId.trim().isEmpty()) {
            return "ERROR: Employee ID harus diisi";
        }
        if (quantity <= 0) {
            return "ERROR: Jumlah harus lebih dari 0";
        }
        if (totalAmount <= 0) {
            return "ERROR: Total harga harus lebih dari 0";
        }
        if (paymentMethod == null || paymentMethod.trim().isEmpty()) {
            return "ERROR: Metode pembayaran harus dipilih";
        }
        if (status == null || status.trim().isEmpty()) {
            return "ERROR: Status transaksi harus dipilih";
        }
        if (loyaltyPointsEarned < 0) {
            return "ERROR: Loyalty Points tidak boleh negatif";
        }
        
        Transaction transaction = new Transaction(customerId, productCode.trim(), 
                                                  employeeId.trim(), quantity, totalAmount);
        transaction.setId(id);
        transaction.setPaymentMethod(paymentMethod.trim());
        transaction.setStatus(status.trim());
        transaction.setLoyaltyPointsEarned(loyaltyPointsEarned);
        transaction.calculateFinalAmount();
        
        int result = transactionDAO.update(transaction);
        
        if (result > 0) {
            return "SUKSES: Transaksi berhasil diupdate";
        } else {
            return "ERROR: Gagal mengupdate transaksi";
        }
    }
    
    // Delete Transaction
    public String deleteTransaction(int id) {
        if (id <= 0) {
            return "ERROR: ID Transaksi tidak valid";
        }
        
        // Get transaction details before deleting
        Transaction transaction = transactionDAO.getTransactionById(id);
        if (transaction == null) {
            return "ERROR: Transaksi tidak ditemukan";
        }
        
        int result = transactionDAO.delete(id);
        
        if (result > 0) {
            // Restore product stock
            Product product = productDAO.getProductByCode(transaction.getProductCode());
            if (product != null) {
                product.addStock(transaction.getQuantity());
                productDAO.update(product, transaction.getProductCode());
            }
            return "SUKSES: Transaksi berhasil dihapus dan stok dikembalikan";
        } else {
            return "ERROR: Gagal menghapus transaksi";
        }
    }
    
    // Get Transactions with Pagination
    public List<Transaction> getTransactionPage(int page, int limit) {
        try {
            int offset = (page - 1) * limit;
            return transactionDAO.getTransactionWithPagination(limit, offset);
        } catch (SQLException e) {
            Logger.getLogger(TransactionController.class.getName())
                .log(Level.SEVERE, "Error getting transaction page", e);
            return List.of();
        }
    }
    
    // Get Total Pages
    public int getTotalPages(int limit) {
        int total = transactionDAO.getTotalTransactionCount();
        if (total == 0) return 1;
        return (int) Math.ceil((double) total / limit);
    }
    
    // Search Transactions
    public List<Transaction> searchTransaction(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return List.of();
        }
        return transactionDAO.searchTransaction(keyword.trim());
    }
    
    // Get Transactions by Customer
    public List<Transaction> getTransactionByCustomer(int customerId) {
        if (customerId <= 0) {
            return List.of();
        }
        return transactionDAO.getTransactionByCustomerId(customerId);
    }
    
    // Get Transaction by ID
    public Transaction getTransactionById(int id) {
        if (id <= 0) {
            return null;
        }
        return transactionDAO.getTransactionById(id);
    }
    
    // Get Sales Report
    public String getSalesReport(String date, int month, int year) {
        try {
            StringBuilder report = new StringBuilder();
            report.append("=== LAPORAN PENJUALAN ===\n");
            
            if (date != null && !date.isEmpty()) {
                double dailySales = transactionDAO.getTotalSalesByDate(date);
                report.append("Tanggal: ").append(date).append("\n");
                report.append("Total Penjualan: Rp ").append(String.format("%,.2f", dailySales)).append("\n");
            }
            
            if (month > 0 && year > 0) {
                double monthlySales = transactionDAO.getTotalSalesByMonth(month, year);
                report.append("Bulan ").append(month).append("/").append(year).append(": ");
                report.append("Rp ").append(String.format("%,.2f", monthlySales)).append("\n");
            }
            
            // Get total transactions count
            int totalTransactions = transactionDAO.getTotalTransactionCount();
            report.append("Total Transaksi: ").append(totalTransactions).append("\n");
            
            return report.toString();
            
        } catch (Exception e) {
            Logger.getLogger(TransactionController.class.getName())
                .log(Level.SEVERE, "Error generating sales report", e);
            return "ERROR: Gagal menghasilkan laporan penjualan: " + e.getMessage();
        }
    }
    
    // Cancel Transaction
    public String cancelTransaction(int id) {
        if (id <= 0) {
            return "ERROR: ID Transaksi tidak valid";
        }
        
        Transaction transaction = transactionDAO.getTransactionById(id);
        if (transaction == null) {
            return "ERROR: Transaksi tidak ditemukan";
        }
        
        transaction.setStatus("Cancelled");
        int result = transactionDAO.update(transaction);
        
        if (result > 0) {
            // Restore product stock
            Product product = productDAO.getProductByCode(transaction.getProductCode());
            if (product != null) {
                product.addStock(transaction.getQuantity());
                productDAO.update(product, transaction.getProductCode());
            }
            return "SUKSES: Transaksi berhasil dibatalkan dan stok dikembalikan";
        } else {
            return "ERROR: Gagal membatalkan transaksi";
        }
    }
    
    // Get Total Sales for Dashboard
    public double getTotalSalesToday() {
        java.util.Date date = new java.util.Date();
        java.sql.Date sqlDate = new java.sql.Date(date.getTime());
        return transactionDAO.getTotalSalesByDate(sqlDate.toString());
    }
    
    public double getTotalSalesThisMonth() {
        java.util.Calendar cal = java.util.Calendar.getInstance();
        int month = cal.get(java.util.Calendar.MONTH) + 1;
        int year = cal.get(java.util.Calendar.YEAR);
        return transactionDAO.getTotalSalesByMonth(month, year);
    }
}