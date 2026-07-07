package controller;

import java.util.List;
import model.Customer;
import dao.CustomerDAO;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CustomerController {
    private CustomerDAO customerDAO = new CustomerDAO();
    
    public String saveCustomer(String cardID, String name, String membershipId, 
                               String membershipLevel, int loyaltyPoints, String oldMembershipId) {
        try {
            // VALIDASI 
            StringBuilder errors = new StringBuilder();
            
            if (cardID == null || cardID.trim().isEmpty()) {
                errors.append("- ID Card harus diisi\n");
            }
            if (name == null || name.trim().isEmpty()) {
                errors.append("- Nama harus diisi\n");
            } else if (!name.matches("^[a-zA-Z\\s]+$")) {
                errors.append("- Nama hanya boleh berisi huruf dan spasi\n");
            }
            if (membershipId == null || membershipId.trim().isEmpty()) {
                errors.append("- Membership ID harus diisi\n");
            } else if (!membershipId.matches("^[A-Z0-9]+$")) {
                errors.append("- Membership ID hanya boleh huruf kapital dan angka\n");
            }
            if (membershipLevel == null || membershipLevel.trim().isEmpty()) {
                errors.append("- Membership Level harus dipilih\n");
            }
            if (loyaltyPoints < 0) {
                errors.append("- Loyalty Points tidak boleh negatif\n");
            }
            
            if (errors.length() > 0) {
                return "ERROR: " + errors.toString();
            }
            
            // MEMBUAT OBJEK CUSTOMER DI CONTROLLER
            Customer customer = new Customer(cardID.trim(), name.trim(), 
                                            membershipId.trim(), membershipLevel.trim());
            customer.setLoyaltyPoints(loyaltyPoints);
            
            int result;
            if (oldMembershipId != null && !oldMembershipId.isEmpty()) {
                // UPDATE
                result = customerDAO.update(customer, oldMembershipId);
                return result > 0 ? "SUKSES: Data pelanggan berhasil diperbarui!" 
                                 : "ERROR: Gagal memperbarui data pelanggan";
            } else {
                // CREATE
                result = customerDAO.create(customer);
                return result > 0 ? "SUKSES: Pelanggan berhasil ditambahkan!" 
                                 : "ERROR: Gagal menambahkan pelanggan baru";
            }
            
        } catch (Exception e) {
            Logger.getLogger(CustomerController.class.getName())
                .log(Level.SEVERE, "Error saving customer", e);
            return "ERROR: Terjadi kesalahan sistem: " + e.getMessage();
        }
    }
    
    public String deleteCustomer(String membershipId) {
        try {
            if (membershipId == null || membershipId.trim().isEmpty()) {
                return "ERROR: Membership ID tidak valid";
            }
            
            int result = customerDAO.delete(membershipId.trim());
            return result > 0 ? "SUKSES: Pelanggan berhasil dihapus!" 
                             : "ERROR: Gagal menghapus pelanggan";
            
        } catch (Exception e) {
            Logger.getLogger(CustomerController.class.getName())
                .log(Level.SEVERE, "Error deleting customer", e);
            return "ERROR: Terjadi kesalahan sistem: " + e.getMessage();
        }
    }
    
    public List<Customer> getCustomerPage(int page, int limit) throws SQLException {
        if (page < 1) page = 1;
        if (limit < 1) limit = 5;
        
        int offset = (page - 1) * limit;
        return customerDAO.getCustomerWithPagination(limit, offset);
    }
    
    public int getTotalPages(int limit) throws SQLException {
        if (limit < 1) limit = 5;
        
        int totalRecords = customerDAO.getTotalCustomerCount();
        return (int) Math.ceil((double) totalRecords / limit);
    }
    
    public List<Customer> searchCustomer(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return List.of();
        }
        return customerDAO.searchCustomer(keyword.trim());
    }
    
    public List<Customer> getAllCustomers() throws SQLException {
        return customerDAO.getCustomer();
    }
    
    public Customer getCustomerByMembershipId(String membershipId) {
        if (membershipId == null || membershipId.trim().isEmpty()) {
            return null;
        }
        return customerDAO.getCustomerByMembershipId(membershipId.trim());
    }
    
    public String updateLoyaltyPoints(String membershipId, int points) {
        try {
            if (membershipId == null || membershipId.trim().isEmpty()) {
                return "ERROR: Membership ID tidak valid";
            }
            if (points < 0) {
                return "ERROR: Points tidak boleh negatif";
            }
            
            Customer customer = customerDAO.getCustomerByMembershipId(membershipId.trim());
            if (customer == null) {
                return "ERROR: Pelanggan tidak ditemukan";
            }
            
            customer.addLoyaltyPoints(points);
            int result = customerDAO.updateLoyaltyPoints(membershipId.trim(), customer.getLoyaltyPoints());
            
            return result > 0 ? "SUKSES: Loyalty points berhasil diperbarui!" 
                             : "ERROR: Gagal memperbarui loyalty points";
            
        } catch (Exception e) {
            Logger.getLogger(CustomerController.class.getName())
                .log(Level.SEVERE, "Error updating loyalty points", e);
            return "ERROR: Terjadi kesalahan sistem: " + e.getMessage();
        }
    }
}