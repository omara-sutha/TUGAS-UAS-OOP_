package model;

import java.util.ArrayList;

public class Employee extends Person {
    
    private String employeeId;
    private String position; // Manager, Barista, Cashier, Cleaner
    private double salary;
    private ArrayList<Transaction> transactionList;
    
    public Employee() {
        super("", ""); 
        this.transactionList = new ArrayList<>();
    }
    
    public Employee(String idCard, String name, String employeeId, String position, double salary){
        super(idCard, name);
        this.employeeId = employeeId;
        this.position = position;
        this.salary = salary;
        this.transactionList = new ArrayList<>();
    }
    
    @Override
    public String toString(){
        return this.name + " - " + position;
    }
    
    public String getEmployeeId() {
        return employeeId;
    }
    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }
    
    public String getPosition() {
        return position;
    }
    public void setPosition(String position) {
        this.position = position;
    }
    
    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
    
    public ArrayList<Transaction> getTransactionList(){ 
        return transactionList; 
    }
    public void addTransaction(Transaction transaction){ 
        transactionList.add(transaction);
    }
    
    public double calculateSalaryPerHour(int hoursWorked) {
        double hourlyRate = 0;
        if (position.equalsIgnoreCase("Manager")) {
            hourlyRate = 50000;
        } else if (position.equalsIgnoreCase("Barista")) {
            hourlyRate = 30000;
        } else if (position.equalsIgnoreCase("Cashier")) {
            hourlyRate = 25000;
        } else {
            hourlyRate = 20000;
        }
        return hoursWorked * hourlyRate;
    }
}