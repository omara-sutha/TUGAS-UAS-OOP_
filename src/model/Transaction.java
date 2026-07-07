package model;

import java.sql.Timestamp;
import java.util.ArrayList;

public class Transaction {
    private int id;
    private int customerId;       
    private String productCode;
    private String employeeId;
    private double totalAmount;
    private double tax;
    private double discount;
    private double finalAmount;
    private String paymentMethod; // Cash, Credit Card, E-Wallet
    private int quantity;
    private String status; // Pending, Completed, Cancelled
    private int loyaltyPointsEarned;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    
    // Relational objects
    private Customer customer;
    private Product product;
    private Employee employee;

    public Transaction() {
        this.tax = 0.11; // 11% VAT
        this.discount = 0;
        this.status = "Pending";
    }

    public Transaction(int customerId, String productCode, String employeeId, 
                       int quantity, double totalAmount) {
        this.customerId = customerId;
        this.productCode = productCode;
        this.employeeId = employeeId;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
        this.tax = 0.11;
        this.discount = 0;
        this.status = "Pending";
        calculateFinalAmount();
    }

    public void calculateFinalAmount() {
        this.finalAmount = totalAmount + (totalAmount * tax) - discount;
    }
    
    public void setPaymentMethodBasedOnAmount() {
        if (totalAmount >= 100000) {
            this.paymentMethod = "Cash";
        } else if (totalAmount >= 50000) {
            this.paymentMethod = "Credit Card";
        } else if (totalAmount >= 25000) {
            this.paymentMethod = "E-Wallet";
        } else {
            this.paymentMethod = "Cash";
        }
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }
    
    public String getProductCode() { return productCode; }
    public void setProductCode(String productCode) { this.productCode = productCode; }
    
    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }
    
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { 
        this.totalAmount = totalAmount;
        calculateFinalAmount();
        setPaymentMethodBasedOnAmount();
    }
    
    public double getTax() { return tax; }
    public void setTax(double tax) { 
        this.tax = tax;
        calculateFinalAmount();
    }
    
    public double getDiscount() { return discount; }
    public void setDiscount(double discount) { 
        this.discount = discount;
        calculateFinalAmount();
    }
    
    public double getFinalAmount() { return finalAmount; }
    public void setFinalAmount(double finalAmount) { this.finalAmount = finalAmount; }
    
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public int getLoyaltyPointsEarned() { return loyaltyPointsEarned; }
    public void setLoyaltyPointsEarned(int loyaltyPointsEarned) { 
        this.loyaltyPointsEarned = loyaltyPointsEarned; 
    }
    
    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
    
    public Timestamp getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Timestamp updatedAt) { this.updatedAt = updatedAt; }
    
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    
    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
    
    public Employee getEmployee() { return employee; }
    public void setEmployee(Employee employee) { this.employee = employee; }
}