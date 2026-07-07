package controller;

import model.Employee;
import dao.EmployeeDAO;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class EmployeeController {
    private EmployeeDAO employeeDAO = new EmployeeDAO();
    
    public String saveEmployee(String cardID, String name, String employeeId, 
                               String position, double salary, String oldEmployeeId) {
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
            if (employeeId == null || employeeId.trim().isEmpty()) {
                errors.append("- Employee ID harus diisi\n");
            } else if (!employeeId.matches("^[A-Z0-9]+$")) {
                errors.append("- Employee ID hanya boleh huruf kapital dan angka\n");
            }
            if (position == null || position.trim().isEmpty()) {
                errors.append("- Posisi harus diisi\n");
            }
            if (salary < 0) {
                errors.append("- Gaji tidak boleh negatif\n");
            }
            
            if (errors.length() > 0) {
                return "ERROR: " + errors.toString();
            }
            
            // MEMBUAT OBJEK EMPLOYEE DI CONTROLLER
            Employee employee = new Employee(cardID.trim(), name.trim(), 
                                            employeeId.trim(), position.trim(), salary);
            
            int result;
            if (oldEmployeeId != null && !oldEmployeeId.isEmpty()) {
                // UPDATE
                result = employeeDAO.update(employee, oldEmployeeId);
                return result > 0 ? "SUKSES: Data karyawan berhasil diperbarui!" 
                                 : "ERROR: Gagal memperbarui data karyawan";
            } else {
                // CREATE
                result = employeeDAO.create(employee);
                return result > 0 ? "SUKSES: Karyawan berhasil ditambahkan!" 
                                 : "ERROR: Gagal menambahkan karyawan baru";
            }
            
        } catch (Exception e) {
            Logger.getLogger(EmployeeController.class.getName())
                .log(Level.SEVERE, "Error saving employee", e);
            return "ERROR: Terjadi kesalahan sistem: " + e.getMessage();
        }
    }
    
    // Method untuk menghapus employee
    public String deleteEmployee(String employeeId) {
        try {
            if (employeeId == null || employeeId.trim().isEmpty()) {
                return "ERROR: Employee ID tidak valid";
            }
            
            int result = employeeDAO.delete(employeeId.trim());
            return result > 0 ? "SUKSES: Karyawan berhasil dihapus!" 
                             : "ERROR: Gagal menghapus karyawan";
            
        } catch (Exception e) {
            Logger.getLogger(EmployeeController.class.getName())
                .log(Level.SEVERE, "Error deleting employee", e);
            return "ERROR: Terjadi kesalahan sistem: " + e.getMessage();
        }
    }
    
    // Get employees dengan pagination
    public List<Employee> getEmployeePage(int page, int limit) {
        if (page < 1) page = 1;
        if (limit < 1) limit = 5;
        
        int offset = (page - 1) * limit;
        return employeeDAO.getEmployeeWithPagination(limit, offset);
    }
    
    // Get total pages
    public int getTotalPages(int limit) {
        if (limit < 1) limit = 5;
        
        int totalRecords = employeeDAO.getTotalEmployeeCount();
        return (int) Math.ceil((double) totalRecords / limit);
    }
    
    public List<Employee> getAllEmployees() {
        return employeeDAO.getEmployee();
    }
    
    public List<Employee> searchEmployee(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllEmployees();
        }
        return employeeDAO.searchEmployee(keyword.trim());
    }
    
    public Employee getEmployeeByEmployeeId(String employeeId) {
        if (employeeId == null || employeeId.trim().isEmpty()) {
            return null;
        }
        return employeeDAO.getEmployeeByEmployeeId(employeeId.trim());
    }
    
    public List<Employee> getEmployeesByPosition(String position) {
        if (position == null || position.trim().isEmpty()) {
            return List.of();
        }
        return employeeDAO.getEmployeesByPosition(position.trim());
    }
    
   public String calculateSalary(String employeeId, int hoursWorked) {
    try {
        if (employeeId == null || employeeId.trim().isEmpty()) {
            return "ERROR: Employee ID tidak valid";
        }
        if (hoursWorked <= 0) {
            return "ERROR: Jam kerja harus lebih dari 0";
        }
        
        Employee employee = employeeDAO.getEmployeeByEmployeeId(employeeId.trim());
        if (employee == null) {
            return "ERROR: Karyawan tidak ditemukan";
        }
        
        double salary = employee.calculateSalaryPerHour(hoursWorked);
        employee.setSalary(salary); // set gaji baru ke object

        int result = employeeDAO.update(employee, employeeId.trim()); // simpan ke database
        if (result > 0) {
            return "SUKSES: Gaji untuk " + employee.getName() + " adalah Rp " + String.format("%,.2f", salary);
        } else {
            return "ERROR: Gagal menyimpan gaji baru ke database";
        }
        
    } catch (Exception e) {
        Logger.getLogger(EmployeeController.class.getName())
            .log(Level.SEVERE, "Error calculating salary", e);
        return "ERROR: Terjadi kesalahan sistem: " + e.getMessage();
    }
   }
}