package model;

public class Product {
    
    private String productCode;
    private String productName;
    private String category; // Coffee, Tea, Non-Coffee, Snack, etc.
    private double price;
    private int stock;
    private String size; // Small, Medium, Large
    private String description;
    
    public Product(){}
    
    public Product(String productCode, String productName, String category, double price, int stock){
        this.productCode = productCode;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.stock = stock;
        this.size = "Regular";
    }
    
    public Product(String productCode, String productName, String category, double price, int stock, String size, String description){
        this.productCode = productCode;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.stock = stock;
        this.size = size;
        this.description = description;
    }
    
    @Override
    public String toString(){
        return this.productName + " - Rp " + price;
    }
    
    public String getProductCode(){
        return productCode;
    }
    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }
    
    public String getProductName(){
        return productName;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }
    
    public String getCategory(){
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    
    public double getPrice(){
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    
    public int getStock(){
        return stock;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }
    
    public String getSize(){
        return size;
    }
    public void setSize(String size) {
        this.size = size;
    }
    
    public String getDescription(){
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    
    public void reduceStock(int quantity) {
        if (this.stock >= quantity) {
            this.stock -= quantity;
        }
    }
    
    public void addStock(int quantity) {
        this.stock += quantity;
    }
    
    public boolean isAvailable(int quantity) {
        return this.stock >= quantity;
    }
}