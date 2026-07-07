/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;
import controller.EmployeeController;
import model.Employee;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import java.util.List;
/**
 *
 * @author Abhitama
 */
public class EmployeeForm extends javax.swing.JFrame {
    
    private final EmployeeController employeeController = new EmployeeController();
    private int currentPage = 1;
    private final int pageSize = 5;
    private String editingEmployeeId = null; // null = mode tambah, terisi = mode update

    /**
     * Creates new form ProductForm
     */
    public EmployeeForm() {
        initComponents();
        setupTableSelectionListener();
        loadEmployeePage();
    }
    
    // ==================== METHOD BANTUAN ====================

private void loadEmployeePage() {
    try {
        List<Employee> employees = employeeController.getEmployeePage(currentPage, pageSize);
        tampilkanEmployeeDiTabel(employees);
    } catch (Exception e) {
        tampilkanError(e);
    }
}

private void tampilkanEmployeeDiTabel(List<Employee> employees) {
    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
    model.setRowCount(0);
    for (Employee emp : employees) {
        model.addRow(new Object[]{
            emp.getEmployeeId(), emp.getName(), emp.getPosition(), emp.getSalary()
        });
    }
}

private void setupTableSelectionListener() {
    jTable1.getSelectionModel().addListSelectionListener(e -> {
        if (!e.getValueIsAdjusting() && jTable1.getSelectedRow() != -1) {
            int row = jTable1.getSelectedRow();
            String employId = jTable1.getValueAt(row, 0).toString();
            Employee emp = employeeController.getEmployeeByEmployeeId(employId);
            if (emp != null) {
                isiFormDariEmployee(emp);
            }
        }
    });
}

private void isiFormDariEmployee(Employee emp) {
    editingEmployeeId = emp.getEmployeeId();
    jTextFieldIDCard.setText(emp.getIdCard());
    jTextFieldNamaEmploy.setText(emp.getName());
    jTextFieldEmployID.setText(emp.getEmployeeId());
    jTextFieldEmployID.setEditable(false);
    jComboBoxJabatan.setSelectedItem(emp.getPosition());
    jTextFieldGaji.setText(String.valueOf(emp.getSalary()));
    jTextFieldJamKerja.setText("");
}

private void clearForm() {
    editingEmployeeId = null;
    jTextFieldIDCard.setText("");
    jTextFieldNamaEmploy.setText("");
    jTextFieldEmployID.setText("");
    jTextFieldEmployID.setEditable(true);
    jComboBoxJabatan.setSelectedIndex(0);
    jTextFieldGaji.setText("");
    jTextFieldJamKerja.setText("");
    jTable1.clearSelection();
}

private void tampilkanHasil(String result) {
    if (result.startsWith("SUKSES")) {
        JOptionPane.showMessageDialog(this, result.replace("SUKSES: ", ""), "Berhasil", JOptionPane.INFORMATION_MESSAGE);
    } else {
        JOptionPane.showMessageDialog(this, result.replace("ERROR: ", ""), "Gagal", JOptionPane.ERROR_MESSAGE);
    }
}

private void tampilkanError(Exception e) {
    JOptionPane.showMessageDialog(this, "Terjadi kesalahan: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    e.printStackTrace();
}

private boolean validateEmployeeForm() {
    String idCard = jTextFieldIDCard.getText().trim();
    if (idCard.isEmpty()) {
        JOptionPane.showMessageDialog(this, "ID Card wajib diisi", "Validasi Gagal", JOptionPane.WARNING_MESSAGE);
        jTextFieldIDCard.requestFocus();
        return false;
    }
    
    String nama = jTextFieldNamaEmploy.getText().trim();
    if (nama.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Nama wajib diisi", "Validasi Gagal", JOptionPane.WARNING_MESSAGE);
        jTextFieldNamaEmploy.requestFocus();
        return false;
    }
    
    String employId = jTextFieldEmployID.getText().trim();
    if (employId.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Employee ID wajib diisi", "Validasi Gagal", JOptionPane.WARNING_MESSAGE);
        jTextFieldEmployID.requestFocus();
        return false;
    }
    
    String gajiText = jTextFieldGaji.getText().trim();
    if (gajiText.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Gaji wajib diisi", "Validasi Gagal", JOptionPane.WARNING_MESSAGE);
        jTextFieldGaji.requestFocus();
        return false;
    }
    
    try {
        double gaji = Double.parseDouble(gajiText);
        if (gaji < 0) {
            JOptionPane.showMessageDialog(this, "Gaji tidak boleh negatif", "Validasi Gagal", JOptionPane.WARNING_MESSAGE);
            jTextFieldGaji.requestFocus();
            return false;
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Gaji harus berupa angka", "Validasi Gagal", JOptionPane.WARNING_MESSAGE);
        jTextFieldGaji.requestFocus();
        return false;
    }
    
    return true;
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jTextFieldIDCard = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jTextFieldEmployID = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jTextFieldNamaEmploy = new javax.swing.JTextField();
        jComboBoxJabatan = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jTextFieldGaji = new javax.swing.JTextField();
        jButtonSimpan = new javax.swing.JButton();
        jButtonDelete = new javax.swing.JButton();
        jTextFieldSearch = new javax.swing.JTextField();
        jButtonClearForm = new javax.swing.JButton();
        jButtonSearch = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel8 = new javax.swing.JLabel();
        jButtonNext = new javax.swing.JButton();
        jButtonPrev = new javax.swing.JButton();
        jButtonHitungGaji = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jTextFieldJamKerja = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setText("ID card");

        jTextFieldIDCard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldIDCardActionPerformed(evt);
            }
        });

        jLabel2.setText("Employee ID");

        jTextFieldEmployID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldEmployIDActionPerformed(evt);
            }
        });

        jLabel5.setText("Nama");

        jLabel6.setText("Jabatan");

        jTextFieldNamaEmploy.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldNamaEmployActionPerformed(evt);
            }
        });

        jComboBoxJabatan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Manager", "Barista", "Cashier", "Cleaner", "Supervisor" }));
        jComboBoxJabatan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBoxJabatanActionPerformed(evt);
            }
        });

        jLabel4.setText("Gaji (Rp)");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jTextFieldGaji, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jTextFieldIDCard, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 182, Short.MAX_VALUE)
                            .addComponent(jTextFieldEmployID, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 268, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jComboBoxJabatan, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jTextFieldNamaEmploy, javax.swing.GroupLayout.DEFAULT_SIZE, 183, Short.MAX_VALUE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(130, 130, 130))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextFieldNamaEmploy, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextFieldIDCard, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jTextFieldEmployID, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jComboBoxJabatan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTextFieldGaji, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        jButtonSimpan.setText("Simpan");
        jButtonSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonSimpanActionPerformed(evt);
            }
        });

        jButtonDelete.setText("Delete");
        jButtonDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonDeleteActionPerformed(evt);
            }
        });

        jTextFieldSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldSearchActionPerformed(evt);
            }
        });

        jButtonClearForm.setText("Clear Form");
        jButtonClearForm.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonClearFormActionPerformed(evt);
            }
        });

        jButtonSearch.setText("Search");
        jButtonSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonSearchActionPerformed(evt);
            }
        });

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Employee ID", "Nama", "Posisi", "Gaji"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jLabel8.setText("EMPLOYEE");

        jButtonNext.setText("Next");
        jButtonNext.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonNextActionPerformed(evt);
            }
        });

        jButtonPrev.setText("Prev");
        jButtonPrev.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonPrevActionPerformed(evt);
            }
        });

        jButtonHitungGaji.setText("Hitung Gaji/Jam");
        jButtonHitungGaji.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonHitungGajiActionPerformed(evt);
            }
        });

        jLabel3.setText("Jam Kerja");

        jTextFieldJamKerja.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldJamKerjaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 745, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButtonSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButtonDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButtonClearForm, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(62, 62, 62)
                        .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextFieldJamKerja, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButtonHitungGaji)
                        .addGap(131, 131, 131))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jTextFieldSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 536, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(32, 32, 32)
                        .addComponent(jButtonSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(372, 372, 372)
                        .addComponent(jLabel8)))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jButtonPrev, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(99, 99, 99)
                .addComponent(jButtonNext, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(288, 288, 288))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonSimpan)
                    .addComponent(jButtonDelete)
                    .addComponent(jButtonClearForm)
                    .addComponent(jButtonHitungGaji)
                    .addComponent(jLabel3)
                    .addComponent(jTextFieldJamKerja, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextFieldSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButtonSearch))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 51, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonNext)
                    .addComponent(jButtonPrev))
                .addGap(23, 23, 23))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonDeleteActionPerformed
        // TODO add your handling code here:
        String employId = jTextFieldEmployID.getText().trim();
    if (employId.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Pilih karyawan pada tabel atau isi employee ID terlebih dahulu", "Peringatan", JOptionPane.WARNING_MESSAGE);
        return;
    }
    int confirm = JOptionPane.showConfirmDialog(this, "Yakin ingin menghapus karyawan " + employId + "?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
    if (confirm != JOptionPane.YES_OPTION) return;

    String result = employeeController.deleteEmployee(employId);
    tampilkanHasil(result);

    if (result.startsWith("SUKSES")) {
        clearForm();
        loadEmployeePage();
    }
    }//GEN-LAST:event_jButtonDeleteActionPerformed

    private void jButtonClearFormActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonClearFormActionPerformed
        // TODO add your handling code here:
        clearForm();
    }//GEN-LAST:event_jButtonClearFormActionPerformed

    private void jButtonPrevActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonPrevActionPerformed
        // TODO add your handling code here:
         if (currentPage > 1) {
        currentPage--;
        loadEmployeePage();
    } else {
        JOptionPane.showMessageDialog(this, "Anda sudah di halaman pertama", "Info", JOptionPane.INFORMATION_MESSAGE);
    }
        
    }//GEN-LAST:event_jButtonPrevActionPerformed

    private void jTextFieldEmployIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldEmployIDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldEmployIDActionPerformed

    private void jTextFieldSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldSearchActionPerformed
        // TODO add your handling code here:
        
    }//GEN-LAST:event_jTextFieldSearchActionPerformed

    private void jTextFieldIDCardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldIDCardActionPerformed
        // TODO add your handling code here:
         jButtonSearchActionPerformed(evt);
    }//GEN-LAST:event_jTextFieldIDCardActionPerformed

    private void jTextFieldNamaEmployActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldNamaEmployActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldNamaEmployActionPerformed

    private void jComboBoxJabatanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxJabatanActionPerformed
        // TODO add your handling code here:

    }//GEN-LAST:event_jComboBoxJabatanActionPerformed

    private void jButtonSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonSimpanActionPerformed
        // TODO add your handling code here:
        if (!validateEmployeeForm()) {
        return;
    }
    
    String idCard = jTextFieldIDCard.getText().trim();
    String nama = jTextFieldNamaEmploy.getText().trim();
    String employId = jTextFieldEmployID.getText().trim();
    String posisi = (String) jComboBoxJabatan.getSelectedItem();
    double gaji = Double.parseDouble(jTextFieldGaji.getText().trim());

    String result = employeeController.saveEmployee(idCard, nama, employId, posisi, gaji, editingEmployeeId);
    tampilkanHasil(result);

    if (result.startsWith("SUKSES")) {
        clearForm();
        currentPage = 1;
        loadEmployeePage();
    }
    }//GEN-LAST:event_jButtonSimpanActionPerformed

    private void jButtonSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonSearchActionPerformed
        // TODO add your handling code here:
        String keyword = jTextFieldSearch.getText().trim();
    if (keyword.isEmpty() || keyword.equals("Pencaharian")) {
        loadEmployeePage();
        return;
    }
    try {
        List<Employee> hasil = employeeController.searchEmployee(keyword);
        if (hasil.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tidak ada karyawan yang ditemukan", "Info", JOptionPane.INFORMATION_MESSAGE);
        }
        tampilkanEmployeeDiTabel(hasil);
    } catch (Exception e) {
        tampilkanError(e);
    }
    }//GEN-LAST:event_jButtonSearchActionPerformed

    private void jButtonNextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonNextActionPerformed
        // TODO add your handling code here:
        try {
        int totalPages = employeeController.getTotalPages(pageSize);
        if (currentPage < totalPages) {
            currentPage++;
            loadEmployeePage();
        } else {
            JOptionPane.showMessageDialog(this, "Anda sudah di halaman terakhir", "Info", JOptionPane.INFORMATION_MESSAGE);
        }
    } catch (Exception e) {
        tampilkanError(e);
    }
    }//GEN-LAST:event_jButtonNextActionPerformed

    private void jTextFieldJamKerjaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldJamKerjaActionPerformed
        // TODO add your handling code here:
        jButtonHitungGajiActionPerformed(evt);
    }//GEN-LAST:event_jTextFieldJamKerjaActionPerformed

    private void jButtonHitungGajiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonHitungGajiActionPerformed
        // TODO add your handling code here:
        
    String employId = jTextFieldEmployID.getText().trim();
    if (employId.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Pilih karyawan pada tabel atau isi employee ID terlebih dahulu", "Peringatan", JOptionPane.WARNING_MESSAGE);
        return;
    }
    
    Employee emp = employeeController.getEmployeeByEmployeeId(employId);
    if (emp == null) {
        JOptionPane.showMessageDialog(this, "Karyawan dengan ID " + employId + " tidak ditemukan", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    
    int jamKerja;
    try {
        jamKerja = Integer.parseInt(jTextFieldJamKerja.getText().trim());
        if (jamKerja <= 0) {
            JOptionPane.showMessageDialog(this, "Jam kerja harus lebih dari 0", "Input tidak valid", JOptionPane.WARNING_MESSAGE);
            return;
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Jam kerja harus berupa angka", "Input tidak valid", JOptionPane.WARNING_MESSAGE);
        return;
    }

    String result = employeeController.calculateSalary(employId, jamKerja);
    tampilkanHasil(result);

    if (result.startsWith("SUKSES")) {
        loadEmployeePage();

        Employee updated = employeeController.getEmployeeByEmployeeId(employId);
        if (updated != null) {
            jTextFieldGaji.setText(String.valueOf(updated.getSalary()));
        }
    }
}//GEN-LAST:event_jButtonHitungGajiActionPerformed

//GEN-LAST:event_jButtonHitungGajiActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(EmployeeForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(EmployeeForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(EmployeeForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(EmployeeForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new EmployeeForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonClearForm;
    private javax.swing.JButton jButtonDelete;
    private javax.swing.JButton jButtonHitungGaji;
    private javax.swing.JButton jButtonNext;
    private javax.swing.JButton jButtonPrev;
    private javax.swing.JButton jButtonSearch;
    private javax.swing.JButton jButtonSimpan;
    private javax.swing.JComboBox<String> jComboBoxJabatan;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextFieldEmployID;
    private javax.swing.JTextField jTextFieldGaji;
    private javax.swing.JTextField jTextFieldIDCard;
    private javax.swing.JTextField jTextFieldJamKerja;
    private javax.swing.JTextField jTextFieldNamaEmploy;
    private javax.swing.JTextField jTextFieldSearch;
    // End of variables declaration//GEN-END:variables
}
