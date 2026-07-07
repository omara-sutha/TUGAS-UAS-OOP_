package model;

import java.util.ArrayList;

public class Customer extends Person {
    
    private int customerId; 
    private String membershipId;
    private String membershipLevel; // Regular, Silver, Gold, Platinum
    private int loyaltyPoints;
    private ArrayList<Transaction> transactionList;
    
    public Customer(String idCard, String name, String membershipId, String membershipLevel){
        super(idCard, name);
        this.membershipId = membershipId;
        this.membershipLevel = membershipLevel;
        this.loyaltyPoints = 0;
        this.transactionList = new ArrayList<>();
    }
    
    public Customer(int customerId, String idCard, String name, String membershipId, String membershipLevel) {
        super(idCard, name);
        this.customerId = customerId;
        this.membershipId = membershipId;
        this.membershipLevel = membershipLevel;
        this.loyaltyPoints = 0;
        this.transactionList = new ArrayList<>();
    }
    
    public Customer() {
        super("", ""); 
        this.transactionList = new ArrayList<>();
    }
    
    @Override
    public String toString(){
        return getName() + " (" + membershipLevel + ")";
    }
    
    public int getCustomerId() { 
        return customerId; 
    }
    public void setCustomerId(int customerId) { 
        this.customerId = customerId; 
    }
    
    public String getMembershipId(){ 
        return membershipId; 
    }
    public void setMembershipId(String membershipId) { 
        this.membershipId = membershipId; 
    }
    
    public String getMembershipLevel(){ 
        return membershipLevel; 
    }
    public void setMembershipLevel(String membershipLevel) { 
        this.membershipLevel = membershipLevel; 
    }
    
    public int getLoyaltyPoints() { 
        return loyaltyPoints; 
    }
    public void setLoyaltyPoints(int loyaltyPoints) {
        this.loyaltyPoints = loyaltyPoints;
        updateMembershipLevel();
    }
    
    public void addLoyaltyPoints(int points) {
        this.loyaltyPoints += points;
        updateMembershipLevel();
    }
    
    private void updateMembershipLevel() {
        if (loyaltyPoints >= 1000) {
            membershipLevel = "Platinum";
        } else if (loyaltyPoints >= 500) {
            membershipLevel = "Gold";
        } else if (loyaltyPoints >= 200) {
            membershipLevel = "Silver";
        } else {
            membershipLevel = "Regular";
        }
    }
    
    public ArrayList<Transaction> getTransactionList(){ 
        return transactionList; 
    }
    public void addTransaction(Transaction transaction){ 
        transactionList.add(transaction);
    }
}