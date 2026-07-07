/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;
import controller.TransactionController;
import model.Customer;
import model.Product;
import model.Employee;
import model.Transaction;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentListener;
import javax.swing.event.DocumentEvent;
import java.util.List;
import java.util.ArrayList;
/**
 *
 * @author Abhitama
 */
public class TranscationForm extends javax.swing.JFrame {
    private final TransactionController transactionController = new TransactionController();
    private int currentPage = 1;
    private final int pageSize = 5;
    private int selectedTransactionId = -1;
    
    private List<Customer> customerList = new ArrayList<>();
    private List<Product> productList = new ArrayList<>();
    private List<Employee> employeeList = new ArrayList<>();

    /**
     * Creates new form ProductForm
     */
    private String currentRole;

public TranscationForm(String role) {
    initComponents();
    this.currentRole = role;
    loadDropdownData();
    setupCalculatedTotalListeners();
    setupTableSelectionListener();
    loadTransactionPage();
    applyRolePermissions();
}

private void applyRolePermissions() {
    if ("Staff".equalsIgnoreCase(currentRole)) {
        jButtonLaporanKeuangan.setEnabled(false);
    }
}
    public TranscationForm() {
        initComponents();
        loadDropdownData();
        
        setupCalculatedTotalListeners();
        setupTableSelectionListener();
        loadTransactionPage();
    }
    private void loadDropdownData() {
    customerList = transactionController.getAllCustomers();
    productList = transactionController.getAllProducts();
    employeeList = transactionController.getAllEmployees();

    jComboBoxCustomer.removeAllItems();
    for (Customer c : customerList) {
        jComboBoxCustomer.addItem(c.toString());
    }

    jComboBoxNamaProduk.removeAllItems();
    for (Product p : productList) {
        jComboBoxNamaProduk.addItem(p.toString());
    }

    jComboBoxEmploy.removeAllItems();
    for (Employee emp : employeeList) {
        jComboBoxEmploy.addItem(emp.toString());
    }
    
    jComboBoxPembayaran.removeAllItems();
jComboBoxPembayaran.addItem("Cash");
jComboBoxPembayaran.addItem("Credit Card");
jComboBoxPembayaran.addItem("E-Wallet");

    hitungTotal();
}

private void setupCalculatedTotalListeners() {
    jComboBoxNamaProduk.addActionListener(e -> hitungTotal());

    DocumentListener listener = new DocumentListener() {
        public void insertUpdate(DocumentEvent e) { hitungTotal(); }
        public void removeUpdate(DocumentEvent e) { hitungTotal(); }
        public void changedUpdate(DocumentEvent e) { hitungTotal(); }
    };
    jTextFieldJumlah.getDocument().addDocumentListener(listener);
}

private void hitungTotal() {
    int productIndex = jComboBoxNamaProduk.getSelectedIndex();
    if (productIndex < 0 || productIndex >= productList.size()) {
        jLabelTotalHarga.setText("Rp 0");
        return;
    }
    int quantity;
    try {
        quantity = Integer.parseInt(jTextFieldJumlah.getText().trim());
    } catch (NumberFormatException e) {
        quantity = 0;
    }
    double total = productList.get(productIndex).getPrice() * quantity;
    jLabelTotalHarga.setText(String.format("Rp %,.0f", total));
}

private void loadTransactionPage() {
    try {
        List<Transaction> transactions = transactionController.getTransactionPage(currentPage, pageSize);
        tampilkanTransaksiDiTabel(transactions);
    } catch (Exception e) {
        tampilkanError(e);
    }
}

private void tampilkanTransaksiDiTabel(List<Transaction> transactions) {
    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
    model.setRowCount(0);
    for (Transaction t : transactions) {
        String namaCustomer = t.getCustomer() != null ? t.getCustomer().getName() : ("#" + t.getCustomerId());
        String namaProduk = t.getProduct() != null ? t.getProduct().getProductName() : t.getProductCode();
        model.addRow(new Object[]{
            t.getId(), namaCustomer, namaProduk, t.getQuantity(), t.getFinalAmount(), t.getStatus()
        });
    }
}

private void setupTableSelectionListener() {
    jTable1.getSelectionModel().addListSelectionListener(e -> {
        if (!e.getValueIsAdjusting() && jTable1.getSelectedRow() != -1) {
            int row = jTable1.getSelectedRow();
            selectedTransactionId = Integer.parseInt(jTable1.getValueAt(row, 0).toString());
        }
    });
}

private void clearForm() {
    selectedTransactionId = -1;
    if (jComboBoxCustomer.getItemCount() > 0) jComboBoxCustomer.setSelectedIndex(0);
    if (jComboBoxNamaProduk.getItemCount() > 0) jComboBoxNamaProduk.setSelectedIndex(0);
    if (jComboBoxEmploy.getItemCount() > 0) jComboBoxEmploy.setSelectedIndex(0);
    jComboBoxPembayaran.setSelectedIndex(0);
    jTextFieldJumlah.setText("");
    jTable1.clearSelection();
    hitungTotal();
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

private boolean validateTransactionForm() {
    // Cek Customer
    if (jComboBoxCustomer.getSelectedIndex() < 0) {
        JOptionPane.showMessageDialog(this, "Silakan pilih Customer", "Validasi Gagal", JOptionPane.WARNING_MESSAGE);
        jComboBoxCustomer.requestFocus();
        return false;
    }
    
    // Cek Product
    if (jComboBoxNamaProduk.getSelectedIndex() < 0) {
        JOptionPane.showMessageDialog(this, "Silakan pilih Produk", "Validasi Gagal", JOptionPane.WARNING_MESSAGE);
        jComboBoxNamaProduk.requestFocus();
        return false;
    }
    
    // Cek Employee
    if (jComboBoxEmploy.getSelectedIndex() < 0) {
        JOptionPane.showMessageDialog(this, "Silakan pilih Karyawan", "Validasi Gagal", JOptionPane.WARNING_MESSAGE);
        jComboBoxEmploy.requestFocus();
        return false;
    }
    
    // Cek Jumlah
    String jumlahText = jTextFieldJumlah.getText().trim();
    if (jumlahText.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Jumlah wajib diisi", "Validasi Gagal", JOptionPane.WARNING_MESSAGE);
        jTextFieldJumlah.requestFocus();
        return false;
    }
    
    try {
        int quantity = Integer.parseInt(jumlahText);
        if (quantity <= 0) {
            JOptionPane.showMessageDialog(this, "Jumlah harus lebih dari 0", "Validasi Gagal", JOptionPane.WARNING_MESSAGE);
            jTextFieldJumlah.requestFocus();
            return false;
        }
        
        // Cek stok
        int productIndex = jComboBoxNamaProduk.getSelectedIndex();
        if (productIndex >= 0 && productIndex < productList.size()) {
            Product product = productList.get(productIndex);
            if (quantity > product.getStock()) {
                JOptionPane.showMessageDialog(this, 
                    "Stok tidak mencukupi!\nStok tersedia: " + product.getStock(), 
                    "Validasi Gagal", 
                    JOptionPane.WARNING_MESSAGE);
                jTextFieldJumlah.requestFocus();
                return false;
            }
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Jumlah harus berupa angka", "Validasi Gagal", JOptionPane.WARNING_MESSAGE);
        jTextFieldJumlah.requestFocus();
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
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jComboBoxEmploy = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jTextFieldJumlah = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jComboBoxPembayaran = new javax.swing.JComboBox<>();
        jComboBoxCustomer = new javax.swing.JComboBox<>();
        jLabelTotalHarga = new javax.swing.JLabel();
        jComboBoxNamaProduk = new javax.swing.JComboBox<>();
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
        jButtonLaporanKeuangan = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setText("Costumer");

        jLabel2.setText("Total Harga");

        jLabel3.setText("Karyawan (kasir)");

        jComboBoxEmploy.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBoxEmploy.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBoxEmployActionPerformed(evt);
            }
        });

        jLabel5.setText("Produk");

        jLabel6.setText("Metode Pembayaran");

        jTextFieldJumlah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldJumlahActionPerformed(evt);
            }
        });

        jLabel7.setText("Jumlah");

        jComboBoxPembayaran.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBoxPembayaran.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBoxPembayaranActionPerformed(evt);
            }
        });

        jComboBoxCustomer.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBoxCustomer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBoxCustomerActionPerformed(evt);
            }
        });

        jLabelTotalHarga.setText("total harga");

        jComboBoxNamaProduk.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBoxNamaProduk.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBoxNamaProdukActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, 243, Short.MAX_VALUE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jComboBoxEmploy, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jComboBoxCustomer, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabelTotalHarga, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 190, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jComboBoxPembayaran, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jTextFieldJumlah, javax.swing.GroupLayout.DEFAULT_SIZE, 243, Short.MAX_VALUE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jComboBoxNamaProduk, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(87, 87, 87))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jComboBoxCustomer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jComboBoxNamaProduk, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel6)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jComboBoxEmploy, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jComboBoxPembayaran, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jTextFieldJumlah)
                    .addComponent(jLabelTotalHarga, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(57, Short.MAX_VALUE))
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
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Customer", "Produk", "Jumlah", "Total", "Status"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jLabel8.setText("CASHEER");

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

        jButtonLaporanKeuangan.setText("Laporan Keuangan");
        jButtonLaporanKeuangan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonLaporanKeuanganActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 745, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                    .addComponent(jButtonSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(18, 18, 18)
                                    .addComponent(jButtonDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(18, 18, 18)
                                    .addComponent(jButtonClearForm, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jButtonLaporanKeuangan))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                    .addComponent(jTextFieldSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 536, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(18, 18, 18)
                                    .addComponent(jButtonSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(349, 349, 349)
                        .addComponent(jLabel8))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(267, 267, 267)
                        .addComponent(jButtonPrev, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(78, 78, 78)
                        .addComponent(jButtonNext, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButtonSimpan)
                            .addComponent(jButtonDelete)
                            .addComponent(jButtonClearForm)
                            .addComponent(jButtonLaporanKeuangan))
                        .addGap(28, 28, 28)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextFieldSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButtonSearch))
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(54, 83, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButtonPrev)
                            .addComponent(jButtonNext))
                        .addGap(32, 32, 32))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonDeleteActionPerformed
        // TODO add your handling code here:
          if (selectedTransactionId <= 0) {
        JOptionPane.showMessageDialog(this, "Pilih transaksi pada tabel terlebih dahulu", "Peringatan", JOptionPane.WARNING_MESSAGE);
        return;
    }
    int confirm = JOptionPane.showConfirmDialog(this, "Yakin ingin menghapus transaksi #" + selectedTransactionId + "? Stok produk akan dikembalikan.", "Konfirmasi", JOptionPane.YES_NO_OPTION);
    if (confirm != JOptionPane.YES_OPTION) return;

    String result = transactionController.deleteTransaction(selectedTransactionId);
    tampilkanHasil(result);

    if (result.startsWith("SUKSES")) {
        resetForm();
        loadDropdownData();
        loadTransactionPage();
    }
    }//GEN-LAST:event_jButtonDeleteActionPerformed

    private void jButtonClearFormActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonClearFormActionPerformed
        // TODO add your handling code here:
         // CEK APAKAH ADA TRANSAKSI YANG DIPILIH
    if (selectedTransactionId > 0) {
        // Konfirmasi pembatalan
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Batalkan transaksi #" + selectedTransactionId + "?\nStok produk akan dikembalikan.", 
            "Konfirmasi Pembatalan", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            // Batalkan transaksi
            String result = transactionController.cancelTransaction(selectedTransactionId);
            tampilkanHasil(result);
            
            if (result.startsWith("SUKSES")) {
                // Reset semua form
                resetForm();
                loadDropdownData();
                loadTransactionPage();
                JOptionPane.showMessageDialog(this, "Transaksi berhasil dibatalkan", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            }
        } else {
            // Jika user memilih NO, tetap bersihkan form tanpa membatalkan
            resetForm();
        }
    } else {
        // Jika tidak ada transaksi yang dipilih, bersihkan form
        resetForm();
    }
}

// METHOD TERPISAH UNTUK RESET FORM
private void resetForm() {
    selectedTransactionId = -1;
    if (jComboBoxCustomer.getItemCount() > 0) jComboBoxCustomer.setSelectedIndex(0);
    if (jComboBoxNamaProduk.getItemCount() > 0) jComboBoxNamaProduk.setSelectedIndex(0);
    if (jComboBoxEmploy.getItemCount() > 0) jComboBoxEmploy.setSelectedIndex(0);
    jComboBoxPembayaran.setSelectedIndex(0);
    jTextFieldJumlah.setText("");
    jTable1.clearSelection();
    hitungTotal();
    }//GEN-LAST:event_jButtonClearFormActionPerformed

    private void jButtonNextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonNextActionPerformed
        // TODO add your handling code here:
         try {
        int totalPages = transactionController.getTotalPages(pageSize);
        if (currentPage < totalPages) {
            currentPage++;
            loadTransactionPage();
        } else {
            JOptionPane.showMessageDialog(this, "Anda sudah di halaman terakhir", "Info", JOptionPane.INFORMATION_MESSAGE);
        }
    } catch (Exception e) {
        tampilkanError(e);
    }
    }//GEN-LAST:event_jButtonNextActionPerformed

    private void jComboBoxCustomerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxCustomerActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBoxCustomerActionPerformed

    private void jComboBoxEmployActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxEmployActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBoxEmployActionPerformed

    private void jComboBoxNamaProdukActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxNamaProdukActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBoxNamaProdukActionPerformed

    private void jComboBoxPembayaranActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxPembayaranActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBoxPembayaranActionPerformed

    private void jTextFieldJumlahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldJumlahActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldJumlahActionPerformed

    private void jButtonSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonSimpanActionPerformed
        // TODO add your handling code here:
          if (!validateTransactionForm()) {
        return;
    }
    
    int customerIndex = jComboBoxCustomer.getSelectedIndex();
    int productIndex = jComboBoxNamaProduk.getSelectedIndex();
    int employeeIndex = jComboBoxEmploy.getSelectedIndex();
    String paymentMethod = (String) jComboBoxPembayaran.getSelectedItem();
    int quantity = Integer.parseInt(jTextFieldJumlah.getText().trim());

    Customer customer = customerList.get(customerIndex);
    Product product = productList.get(productIndex);
    Employee employee = employeeList.get(employeeIndex);
    double totalAmount = product.getPrice() * quantity;

    String result = transactionController.saveTransaction(
        customer.getCustomerId(), product.getProductCode(), employee.getEmployeeId(),
        quantity, totalAmount, paymentMethod
    );
    tampilkanHasil(result);

    if (result.startsWith("SUKSES")) {
        // Reset form (tanpa konfirmasi)
        resetForm();
        currentPage = 1;
        loadDropdownData();
        loadTransactionPage();
    }
    }//GEN-LAST:event_jButtonSimpanActionPerformed

    private void jTextFieldSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldSearchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldSearchActionPerformed

    private void jButtonSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonSearchActionPerformed
        // TODO add your handling code here:
        String keyword = jTextFieldSearch.getText().trim();
    if (keyword.isEmpty() || keyword.equals("Pencaharian")) {
        loadTransactionPage();
        return;
    }
    try {
        List<Transaction> hasil = transactionController.searchTransaction(keyword);
        if (hasil.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tidak ada transaksi yang ditemukan", "Info", JOptionPane.INFORMATION_MESSAGE);
        }
        tampilkanTransaksiDiTabel(hasil);
    } catch (Exception e) {
        tampilkanError(e);
    }
    }//GEN-LAST:event_jButtonSearchActionPerformed

    private void jButtonPrevActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonPrevActionPerformed
        // TODO add your handling code here:
        if (currentPage > 1) {
        currentPage--;
        loadTransactionPage();
    } else {
        JOptionPane.showMessageDialog(this, "Anda sudah di halaman pertama", "Info", JOptionPane.INFORMATION_MESSAGE);
    }
    }//GEN-LAST:event_jButtonPrevActionPerformed

    private void jButtonLaporanKeuanganActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonLaporanKeuanganActionPerformed
        // TODO add your handling code here:
        String bulanStr = JOptionPane.showInputDialog(this, "Masukkan bulan (1-12):", java.time.LocalDate.now().getMonthValue());
    if (bulanStr == null) return;
    String tahunStr = JOptionPane.showInputDialog(this, "Masukkan tahun:", java.time.LocalDate.now().getYear());
    if (tahunStr == null) return;

    try {
        int bulan = Integer.parseInt(bulanStr.trim());
        int tahun = Integer.parseInt(tahunStr.trim());
        String laporan = transactionController.getSalesReport("", bulan, tahun);
        JOptionPane.showMessageDialog(this, laporan, "Laporan Penjualan", JOptionPane.INFORMATION_MESSAGE);
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Bulan dan tahun harus berupa angka", "Input tidak valid", JOptionPane.WARNING_MESSAGE);
    }
    }//GEN-LAST:event_jButtonLaporanKeuanganActionPerformed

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
            java.util.logging.Logger.getLogger(TranscationForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TranscationForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TranscationForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TranscationForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new TranscationForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonClearForm;
    private javax.swing.JButton jButtonDelete;
    private javax.swing.JButton jButtonLaporanKeuangan;
    private javax.swing.JButton jButtonNext;
    private javax.swing.JButton jButtonPrev;
    private javax.swing.JButton jButtonSearch;
    private javax.swing.JButton jButtonSimpan;
    private javax.swing.JComboBox<String> jComboBoxCustomer;
    private javax.swing.JComboBox<String> jComboBoxEmploy;
    private javax.swing.JComboBox<String> jComboBoxNamaProduk;
    private javax.swing.JComboBox<String> jComboBoxPembayaran;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabelTotalHarga;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextFieldJumlah;
    private javax.swing.JTextField jTextFieldSearch;
    // End of variables declaration//GEN-END:variables
}
