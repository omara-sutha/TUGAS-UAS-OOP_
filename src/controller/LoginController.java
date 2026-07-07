/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.EmployeeDAO;
import model.Employee;

public class LoginController {
    private final EmployeeDAO employeeDAO = new EmployeeDAO();

    /**
     * Mengecek username & password ke database.
     * @return "Admin" atau "Staff" jika berhasil, null jika gagal login.
     */
    public String authenticate(String username, String password) {
        Employee emp = employeeDAO.login(username, password);
        
        if (emp == null) {
            return null; // username/password salah
        }

        String pos = emp.getPosition();
        String role = (pos.equalsIgnoreCase("Manager") || pos.equalsIgnoreCase("Supervisor"))
                ? "Admin" : "Staff";
        
        return role;
    }
}
