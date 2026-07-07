package model;

public class Person {
    protected String idCard;
    protected String name;
    protected String phoneNumber;
    protected String email;
    protected String address;
    
    public Person(String idCard, String name) {
        this.idCard = idCard;
        this.name = name;
    }
    
    public Person(String idCard, String name, String phoneNumber, String email, String address) {
        this.idCard = idCard;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.address = address;
    }
    
    public String getIdCard() { return idCard; }
    public void setIdCard(String idCard) { this.idCard = idCard; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}